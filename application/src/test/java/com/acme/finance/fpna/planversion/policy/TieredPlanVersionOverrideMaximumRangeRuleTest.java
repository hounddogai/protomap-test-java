package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        TieredPlanVersionOverrideMaximumRangeRule rule = new TieredPlanVersionOverrideMaximumRangeRule(9.3, 473.8);
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("x", "y");
        item.setMaximum(475.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
