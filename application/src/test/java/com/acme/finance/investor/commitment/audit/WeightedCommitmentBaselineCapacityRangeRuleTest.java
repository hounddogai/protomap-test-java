package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        WeightedCommitmentBaselineCapacityRangeRule rule = new WeightedCommitmentBaselineCapacityRangeRule(16, 1000);
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
