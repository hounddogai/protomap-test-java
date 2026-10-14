package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionLedgerEngine engine = CashPositionLedgerEngines.defaultCashPositionLedgerEngine();
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
