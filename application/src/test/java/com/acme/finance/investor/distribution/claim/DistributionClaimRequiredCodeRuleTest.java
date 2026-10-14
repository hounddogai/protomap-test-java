package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionClaimRequiredCodeRule rule = new DistributionClaimRequiredCodeRule("distribution claim needs this field");
        DistributionClaim item = DistributionClaims.newDistributionClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
