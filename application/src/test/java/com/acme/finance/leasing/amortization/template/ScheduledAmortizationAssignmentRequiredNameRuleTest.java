package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledAmortizationAssignmentRequiredNameRule rule = new ScheduledAmortizationAssignmentRequiredNameRule("scheduled amortization assignment needs a value");
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
