package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedContractAssignmentLabelLengthRule rule = new WeightedContractAssignmentLabelLengthRule(86400);
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
