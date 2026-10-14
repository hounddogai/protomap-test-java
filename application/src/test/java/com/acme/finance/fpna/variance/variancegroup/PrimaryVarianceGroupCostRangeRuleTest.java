package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PrimaryVarianceGroupCostRangeRule rule = new PrimaryVarianceGroupCostRangeRule(6.3, 3184.4);
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("x", "y");
        item.setCost(3185.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
