package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingBankStatementClaimRequiredLabelRule rule = new PendingBankStatementClaimRequiredLabelRule("pending bank statement claim needs this field");
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
