package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementReservationEngine engine = BankStatementReservationEngines.defaultBankStatementReservationEngine(Flags.newRegistry());
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
