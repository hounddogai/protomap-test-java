package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        TieredCovenantClaimContactEmailLengthRule rule = new TieredCovenantClaimContactEmailLengthRule(1000);
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
