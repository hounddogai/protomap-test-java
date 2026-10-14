package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingClaimLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        WithholdingClaimLedgerCodeLengthRule rule = new WithholdingClaimLedgerCodeLengthRule(16);
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("x", "y");
        item.setLedgerCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
