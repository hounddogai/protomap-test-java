package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScheduledDeferralAssignmentCurrencyLengthRule rule = new ScheduledDeferralAssignmentCurrencyLengthRule(1000);
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
