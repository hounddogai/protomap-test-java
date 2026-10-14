package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackCollateralEstimateRequiredCodeRule rule = new FallbackCollateralEstimateRequiredCodeRule("fallback collateral estimate needs a value");
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
