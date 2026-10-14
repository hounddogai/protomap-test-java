package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingLedgerEngine engine = WithholdingLedgerEngines.defaultWithholdingLedgerEngine();
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("code-774", "name-937");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
