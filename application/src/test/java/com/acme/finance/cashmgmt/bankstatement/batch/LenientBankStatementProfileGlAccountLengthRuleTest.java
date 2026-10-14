package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientBankStatementProfileGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LenientBankStatementProfileGlAccountLengthRule rule = new LenientBankStatementProfileGlAccountLengthRule(64);
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
