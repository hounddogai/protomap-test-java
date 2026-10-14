package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionClaimPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        DistributionClaimPhoneLengthRule rule = new DistributionClaimPhoneLengthRule(255);
        DistributionClaim item = DistributionClaims.newDistributionClaim("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
