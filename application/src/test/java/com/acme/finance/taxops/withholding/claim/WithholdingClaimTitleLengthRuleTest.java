package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WithholdingClaimTitleLengthRule rule = new WithholdingClaimTitleLengthRule(16);
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
