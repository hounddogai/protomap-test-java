package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        FallbackBankStatementOverrideGlAccountLengthRule rule = new FallbackBankStatementOverrideGlAccountLengthRule(16);
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
