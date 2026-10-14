package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedDriverCycleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        BatchedDriverCycleWindowDaysRangeRule rule = new BatchedDriverCycleWindowDaysRangeRule(255, 86400);
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
