package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementTemplateCodeLengthRule rule = new BankStatementTemplateCodeLengthRule(255);
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
