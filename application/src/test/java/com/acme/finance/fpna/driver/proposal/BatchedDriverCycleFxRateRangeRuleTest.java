package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedDriverCycleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        BatchedDriverCycleFxRateRangeRule rule = new BatchedDriverCycleFxRateRangeRule(6.7, 3566.8);
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("x", "y");
        item.setFxRate(3568.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
