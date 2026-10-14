package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DistributionClaimNameLengthRule rule = new DistributionClaimNameLengthRule(255);
        DistributionClaim item = DistributionClaims.newDistributionClaim("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
