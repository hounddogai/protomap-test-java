package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationAssignmentRequiredCodeRule rule = new AmortizationAssignmentRequiredCodeRule("amortization assignment needs an entry");
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
