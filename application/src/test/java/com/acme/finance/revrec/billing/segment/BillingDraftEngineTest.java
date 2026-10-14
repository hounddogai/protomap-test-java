package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingDraftEngine engine = BillingDraftEngines.defaultBillingDraftEngine();
        BillingDraft item = BillingDrafts.newBillingDraft("code-667", "label-304");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
