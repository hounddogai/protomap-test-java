package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementGroupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BankStatementGroupRequiredSourceRule rule = new BankStatementGroupRequiredSourceRule("bank statement group needs a value");
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
