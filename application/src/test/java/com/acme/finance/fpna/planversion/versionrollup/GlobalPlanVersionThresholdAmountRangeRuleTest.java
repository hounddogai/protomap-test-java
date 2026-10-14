package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionThresholdAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        GlobalPlanVersionThresholdAmountRangeRule rule = new GlobalPlanVersionThresholdAmountRangeRule(0.2, 4190.1);
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("x", "y");
        item.setAmount(4191.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
