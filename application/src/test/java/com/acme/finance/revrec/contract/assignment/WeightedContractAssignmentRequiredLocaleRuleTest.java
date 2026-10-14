package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        WeightedContractAssignmentRequiredLocaleRule rule = new WeightedContractAssignmentRequiredLocaleRule("weighted contract assignment needs a value");
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
