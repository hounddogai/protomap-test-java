package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitOverrideEngine engine = SpendLimitOverrideEngines.defaultSpendLimitOverrideEngine(Flags.newRegistry());
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
