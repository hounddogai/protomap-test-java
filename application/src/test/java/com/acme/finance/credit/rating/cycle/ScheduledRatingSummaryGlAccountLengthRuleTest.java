package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ScheduledRatingSummaryGlAccountLengthRule rule = new ScheduledRatingSummaryGlAccountLengthRule(16);
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
