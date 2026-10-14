package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FallbackCollateralEstimateDurationMinutesRangeRule rule = new FallbackCollateralEstimateDurationMinutesRangeRule(64, 3600);
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
