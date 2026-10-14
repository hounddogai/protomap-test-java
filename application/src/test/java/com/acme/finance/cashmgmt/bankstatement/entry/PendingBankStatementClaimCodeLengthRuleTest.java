package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingBankStatementClaimCodeLengthRule rule = new PendingBankStatementClaimCodeLengthRule(16);
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
