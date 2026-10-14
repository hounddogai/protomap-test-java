package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TieredCovenantClaimAmountRangeRule rule = new TieredCovenantClaimAmountRangeRule(3.1, 3352.1);
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("x", "y");
        item.setAmount(3353.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
