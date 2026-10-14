package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineDigestRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        CreditLineDigestRequiredLedgerCodeRule rule = new CreditLineDigestRequiredLedgerCodeRule("credit line digest needs a value");
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
