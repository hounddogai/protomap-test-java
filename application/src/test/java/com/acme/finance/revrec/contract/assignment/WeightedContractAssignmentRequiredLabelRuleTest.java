package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedContractAssignmentRequiredLabelRule rule = new WeightedContractAssignmentRequiredLabelRule("weighted contract assignment needs a value");
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
