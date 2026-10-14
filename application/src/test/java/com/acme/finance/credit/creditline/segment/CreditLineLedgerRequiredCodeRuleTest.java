package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineLedgerRequiredCodeRule rule = new CreditLineLedgerRequiredCodeRule("credit line ledger needs this field");
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
