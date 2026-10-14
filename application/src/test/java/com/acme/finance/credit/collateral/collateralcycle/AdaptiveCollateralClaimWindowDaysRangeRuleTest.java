package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        AdaptiveCollateralClaimWindowDaysRangeRule rule = new AdaptiveCollateralClaimWindowDaysRangeRule(80, 86400);
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
