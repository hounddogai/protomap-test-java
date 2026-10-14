package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        BatchedScenarioOverrideBookingDateRangeRule rule = new BatchedScenarioOverrideBookingDateRangeRule(120, 1000);
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
