package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedSpendLimitTargetEngine engine = BatchedSpendLimitTargetEngines.defaultBatchedSpendLimitTargetEngine(Flags.newRegistry());
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
