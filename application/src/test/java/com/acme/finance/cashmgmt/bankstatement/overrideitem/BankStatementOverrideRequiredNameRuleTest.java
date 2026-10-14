package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BankStatementOverrideRequiredNameRule rule = new BankStatementOverrideRequiredNameRule("bank statement override needs this field");
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
