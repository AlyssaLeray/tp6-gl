package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void ticketIsNotPrinted() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Le ticket ne doit pas être imprimé");
		// Un refus ne doit modifier ni la balance ni le total
		assertEquals(PRICE - 1, machine.getBalance(), "La balance ne doit pas changer");
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer");
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void ticketIsPrinted(){
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(),"Le ticket doit être imprimé");
	}

	@Test
	//S5 : quand on imprime un ticket la balance est décrémentée du prix du ticket
	void printTicketDecreasesBalanceByPrice() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance n'est pas correctement décrémentée");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket
	void montantMisAJour(){
		machine.insertMoney(PRICE+20);
		assertEquals(0,machine.getTotal(),"le total ne doit pas changer avant l'impression");
		machine.printTicket();
		assertEquals(PRICE,machine.getTotal(),"le total n'a pas correctement été mis à jour");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void refundRendLaBonneMonnaie(){
		machine.insertMoney(PRICE+20);
		machine.printTicket();
		assertEquals(20,machine.refund(),"la monnaie rendue est incorrecte");
	}

	@Test
	// S8 : refund() remet la balance à zéro
	void refundRemetLaBalanceAZero(){
		machine.insertMoney(30);
		machine.refund();
		assertEquals(0,machine.getBalance(),"la balance doit être remise à zéro");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void pasDeMontantNegatifOuNul() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10));
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(0));
		assertEquals(0, machine.getBalance());
	}

	@Test
	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void pasDePrixNegatifOuNul(){
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-10),"pas de prix négatif");
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(0),"pas de prix nul");
	}
}
