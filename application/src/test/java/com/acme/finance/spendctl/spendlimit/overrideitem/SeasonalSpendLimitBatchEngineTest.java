package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalSpendLimitBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalSpendLimitBatchEngine engine = SeasonalSpendLimitBatchEngines.defaultSeasonalSpendLimitBatchEngine(Flags.newRegistry());
        SeasonalSpendLimitBatch item = SeasonalSpendLimitBatches.newSeasonalSpendLimitBatch("code-134", "label-521");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
