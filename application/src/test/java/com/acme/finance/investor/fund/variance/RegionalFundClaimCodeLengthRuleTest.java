package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFundClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalFundClaimCodeLengthRule rule = new RegionalFundClaimCodeLengthRule(3600);
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
