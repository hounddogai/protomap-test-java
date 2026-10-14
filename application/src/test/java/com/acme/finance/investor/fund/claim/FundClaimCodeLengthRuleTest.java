package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundClaimCodeLengthRule rule = new FundClaimCodeLengthRule(64);
        FundClaim item = FundClaims.newFundClaim("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
