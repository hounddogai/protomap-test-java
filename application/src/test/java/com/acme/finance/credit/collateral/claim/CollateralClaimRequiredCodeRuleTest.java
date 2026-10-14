package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralClaimRequiredCodeRule rule = new CollateralClaimRequiredCodeRule("collateral claim needs an entry");
        CollateralClaim item = CollateralClaims.newCollateralClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
