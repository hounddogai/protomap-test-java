package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAssignmentApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AmortizationAssignmentApprovalLimitRangeRule rule = new AmortizationAssignmentApprovalLimitRangeRule(0.8, 4604.2);
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("x", "y");
        item.setApprovalLimit(4605.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
