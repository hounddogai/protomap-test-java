package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        StrictBankStatementClaimInvoiceRefLengthRule rule = new StrictBankStatementClaimInvoiceRefLengthRule(3600);
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("x", "y");
        item.setInvoiceRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
