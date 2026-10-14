package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBundleQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PlanVersionBundleQuantityRangeRule rule = new PlanVersionBundleQuantityRangeRule(16, 120);
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
