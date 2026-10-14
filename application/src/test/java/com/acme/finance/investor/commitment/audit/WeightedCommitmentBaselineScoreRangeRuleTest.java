package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        WeightedCommitmentBaselineScoreRangeRule rule = new WeightedCommitmentBaselineScoreRangeRule(2.6, 714.5);
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("x", "y");
        item.setScore(716.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
