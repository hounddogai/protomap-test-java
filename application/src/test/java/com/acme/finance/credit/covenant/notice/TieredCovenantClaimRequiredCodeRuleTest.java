package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredCovenantClaimRequiredCodeRule rule = new TieredCovenantClaimRequiredCodeRule("tiered covenant claim needs this field");
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
