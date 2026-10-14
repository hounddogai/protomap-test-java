package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        AdaptiveCollateralClaimRequiredFiscalPeriodRule rule = new AdaptiveCollateralClaimRequiredFiscalPeriodRule("adaptive collateral claim needs this field");
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
