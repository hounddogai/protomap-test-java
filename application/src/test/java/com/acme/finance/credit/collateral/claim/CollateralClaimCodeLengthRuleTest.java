package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralClaimCodeLengthRule rule = new CollateralClaimCodeLengthRule(16);
        CollateralClaim item = CollateralClaims.newCollateralClaim("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
