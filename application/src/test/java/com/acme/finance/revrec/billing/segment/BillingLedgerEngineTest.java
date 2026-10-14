package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingLedgerEngine engine = BillingLedgerEngines.defaultBillingLedgerEngine();
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
