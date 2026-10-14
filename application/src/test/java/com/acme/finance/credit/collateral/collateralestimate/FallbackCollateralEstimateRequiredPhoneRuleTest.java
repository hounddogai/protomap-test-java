package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        FallbackCollateralEstimateRequiredPhoneRule rule = new FallbackCollateralEstimateRequiredPhoneRule("fallback collateral estimate needs a value");
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
