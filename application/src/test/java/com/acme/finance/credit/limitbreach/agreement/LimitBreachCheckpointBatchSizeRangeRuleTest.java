package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachCheckpointBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        LimitBreachCheckpointBatchSizeRangeRule rule = new LimitBreachCheckpointBatchSizeRangeRule(16, 80);
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("x", "y");
        item.setBatchSize(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
