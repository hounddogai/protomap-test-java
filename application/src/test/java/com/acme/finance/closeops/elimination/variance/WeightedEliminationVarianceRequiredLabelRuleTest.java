package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedEliminationVarianceRequiredLabelRule rule = new WeightedEliminationVarianceRequiredLabelRule("weighted elimination variance needs an entry");
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
