package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        FallbackCollateralEstimateValueDateRangeRule rule = new FallbackCollateralEstimateValueDateRangeRule(80, 86400);
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
