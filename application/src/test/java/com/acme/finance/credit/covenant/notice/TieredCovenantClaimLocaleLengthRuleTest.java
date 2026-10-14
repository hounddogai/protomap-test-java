package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        TieredCovenantClaimLocaleLengthRule rule = new TieredCovenantClaimLocaleLengthRule(64);
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
