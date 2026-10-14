package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalSpendLimitDigestEngine engine = GlobalSpendLimitDigestEngines.defaultGlobalSpendLimitDigestEngine();
        GlobalSpendLimitDigest item = GlobalSpendLimitDigests.newGlobalSpendLimitDigest("code-798", "title-660");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
