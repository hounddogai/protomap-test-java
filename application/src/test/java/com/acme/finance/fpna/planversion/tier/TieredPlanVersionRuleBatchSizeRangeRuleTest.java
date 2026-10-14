package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        TieredPlanVersionRuleBatchSizeRangeRule rule = new TieredPlanVersionRuleBatchSizeRangeRule(64, 255);
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
