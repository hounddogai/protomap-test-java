package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationAssignmentCodeLengthRule rule = new AmortizationAssignmentCodeLengthRule(3600);
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
