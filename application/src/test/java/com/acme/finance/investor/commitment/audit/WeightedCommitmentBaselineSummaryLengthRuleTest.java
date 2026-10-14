package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        WeightedCommitmentBaselineSummaryLengthRule rule = new WeightedCommitmentBaselineSummaryLengthRule(64);
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
