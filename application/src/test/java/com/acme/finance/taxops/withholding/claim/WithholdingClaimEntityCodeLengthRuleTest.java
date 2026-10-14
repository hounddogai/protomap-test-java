package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingClaimEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        WithholdingClaimEntityCodeLengthRule rule = new WithholdingClaimEntityCodeLengthRule(120);
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
