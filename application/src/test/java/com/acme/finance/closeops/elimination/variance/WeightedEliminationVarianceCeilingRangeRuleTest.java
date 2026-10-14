package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        WeightedEliminationVarianceCeilingRangeRule rule = new WeightedEliminationVarianceCeilingRangeRule(5.4, 153.4);
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("x", "y");
        item.setCeiling(154.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
