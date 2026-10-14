package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BankStatementGroupRequiredLabelRule rule = new BankStatementGroupRequiredLabelRule("bank statement group needs a value");
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
