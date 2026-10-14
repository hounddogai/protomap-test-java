package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        WeightedContractAssignmentApprovalLimitRangeRule rule = new WeightedContractAssignmentApprovalLimitRangeRule(2.5, 1364.7);
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("x", "y");
        item.setApprovalLimit(1366.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
