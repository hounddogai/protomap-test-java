package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptiveCollateralClaimTitleLengthRule rule = new AdaptiveCollateralClaimTitleLengthRule(120);
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
