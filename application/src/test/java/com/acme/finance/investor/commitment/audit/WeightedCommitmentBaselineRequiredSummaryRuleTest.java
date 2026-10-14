package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        WeightedCommitmentBaselineRequiredSummaryRule rule = new WeightedCommitmentBaselineRequiredSummaryRule("weighted commitment baseline needs an entry");
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
