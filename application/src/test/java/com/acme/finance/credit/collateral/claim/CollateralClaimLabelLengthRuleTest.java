package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CollateralClaimLabelLengthRule rule = new CollateralClaimLabelLengthRule(80);
        CollateralClaim item = CollateralClaims.newCollateralClaim("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
