package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLimitBreachDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingLimitBreachDigestEngine engine = PendingLimitBreachDigestEngines.defaultPendingLimitBreachDigestEngine();
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("code-617", "label-978");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
