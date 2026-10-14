package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackBankStatementOverrideCodeLengthRule rule = new FallbackBankStatementOverrideCodeLengthRule(32);
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
