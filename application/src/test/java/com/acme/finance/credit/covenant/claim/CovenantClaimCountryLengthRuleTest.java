package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantClaimCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        CovenantClaimCountryLengthRule rule = new CovenantClaimCountryLengthRule(16);
        CovenantClaim item = CovenantClaims.newCovenantClaim("x", "y");
        item.setCountry("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
