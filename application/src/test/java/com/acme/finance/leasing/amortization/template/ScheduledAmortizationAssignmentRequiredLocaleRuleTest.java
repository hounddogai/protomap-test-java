package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ScheduledAmortizationAssignmentRequiredLocaleRule rule = new ScheduledAmortizationAssignmentRequiredLocaleRule(
                "scheduled amortization assignment needs an entry");
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
