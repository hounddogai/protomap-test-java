package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySpendLimitTargetEngine engine = PrimarySpendLimitTargetEngines.defaultPrimarySpendLimitTargetEngine(Flags.newRegistry());
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
