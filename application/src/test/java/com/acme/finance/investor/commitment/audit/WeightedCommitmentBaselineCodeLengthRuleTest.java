package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedCommitmentBaselineCodeLengthRule rule = new WeightedCommitmentBaselineCodeLengthRule(3600);
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
