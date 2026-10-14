package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitDigestEngine engine = SpendLimitDigestEngines.defaultSpendLimitDigestEngine();
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
