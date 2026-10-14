package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        PendingDriverSummaryRateRangeRule rule = new PendingDriverSummaryRateRangeRule(4.4, 4601.7);
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("x", "y");
        item.setRate(4603.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
