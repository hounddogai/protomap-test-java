package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackCollateralThresholdLabelLengthRule rule = new FallbackCollateralThresholdLabelLengthRule(1000);
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
