package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        CappedBankStatementDigestRequiredCounterpartyRule rule = new CappedBankStatementDigestRequiredCounterpartyRule("capped bank statement digest needs this field");
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
