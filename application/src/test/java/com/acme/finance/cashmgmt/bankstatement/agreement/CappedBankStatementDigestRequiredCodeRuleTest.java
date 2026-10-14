package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedBankStatementDigestRequiredCodeRule rule = new CappedBankStatementDigestRequiredCodeRule("capped bank statement digest needs a value");
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
