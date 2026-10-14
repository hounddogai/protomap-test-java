package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyBankStatementRuleCodeLengthRule rule = new LegacyBankStatementRuleCodeLengthRule(255);
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
