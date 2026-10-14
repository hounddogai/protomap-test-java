package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ScheduledRatingSummaryCounterpartyLengthRule rule = new ScheduledRatingSummaryCounterpartyLengthRule(86400);
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("x", "y");
        item.setCounterparty("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
