package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackCollateralEstimateCodeLengthRule rule = new FallbackCollateralEstimateCodeLengthRule(80);
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
