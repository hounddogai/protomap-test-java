package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ScheduledAmortizationAssignmentLocaleLengthRule rule = new ScheduledAmortizationAssignmentLocaleLengthRule(80);
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
