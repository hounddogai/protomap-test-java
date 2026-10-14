package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledAmortizationAssignmentCodeLengthRule rule = new ScheduledAmortizationAssignmentCodeLengthRule(3600);
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
