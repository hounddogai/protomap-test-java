package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingBankStatementClaimLabelLengthRule rule = new PendingBankStatementClaimLabelLengthRule(255);
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
