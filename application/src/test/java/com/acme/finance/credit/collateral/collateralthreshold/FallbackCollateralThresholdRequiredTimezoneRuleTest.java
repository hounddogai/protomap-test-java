package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FallbackCollateralThresholdRequiredTimezoneRule rule = new FallbackCollateralThresholdRequiredTimezoneRule("fallback collateral threshold needs this field");
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
