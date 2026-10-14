package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleCheckpointBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ScheduleCheckpointBatchSizeRangeRule rule = new ScheduleCheckpointBatchSizeRangeRule(16, 80);
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("x", "y");
        item.setBatchSize(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
