package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PendingDriverSummaryGraceDaysRangeRule rule = new PendingDriverSummaryGraceDaysRangeRule(80, 120);
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
