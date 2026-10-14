package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnClaimGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        StatutoryReturnClaimGlAccountLengthRule rule = new StatutoryReturnClaimGlAccountLengthRule(86400);
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
