package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingClaimCodeLengthRule rule = new WithholdingClaimCodeLengthRule(64);
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
