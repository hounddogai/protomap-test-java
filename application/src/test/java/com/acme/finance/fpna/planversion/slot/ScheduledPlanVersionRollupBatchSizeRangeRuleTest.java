package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ScheduledPlanVersionRollupBatchSizeRangeRule rule = new ScheduledPlanVersionRollupBatchSizeRangeRule(64, 1000);
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
