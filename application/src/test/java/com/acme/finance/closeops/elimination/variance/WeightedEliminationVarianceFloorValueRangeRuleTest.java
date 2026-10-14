package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        WeightedEliminationVarianceFloorValueRangeRule rule = new WeightedEliminationVarianceFloorValueRangeRule(9.8, 819.2);
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("x", "y");
        item.setFloorValue(820.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
