package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        WeightedContractAssignmentLocaleLengthRule rule = new WeightedContractAssignmentLocaleLengthRule(64);
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
