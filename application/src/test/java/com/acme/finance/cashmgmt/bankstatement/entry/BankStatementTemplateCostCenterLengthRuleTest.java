package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTemplateCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        BankStatementTemplateCostCenterLengthRule rule = new BankStatementTemplateCostCenterLengthRule(64);
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("x", "y");
        item.setCostCenter("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
