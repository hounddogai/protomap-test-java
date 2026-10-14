package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        CappedBankStatementDigestContactEmailLengthRule rule = new CappedBankStatementDigestContactEmailLengthRule(3600);
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
