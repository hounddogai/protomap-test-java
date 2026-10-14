package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackBankStatementOverrideNameLengthRule rule = new FallbackBankStatementOverrideNameLengthRule(3600);
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
