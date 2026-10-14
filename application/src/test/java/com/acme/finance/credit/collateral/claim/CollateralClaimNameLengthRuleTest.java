package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CollateralClaimNameLengthRule rule = new CollateralClaimNameLengthRule(255);
        CollateralClaim item = CollateralClaims.newCollateralClaim("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
