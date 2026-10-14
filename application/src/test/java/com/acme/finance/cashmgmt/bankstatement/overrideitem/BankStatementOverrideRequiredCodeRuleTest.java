package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementOverrideRequiredCodeRule rule = new BankStatementOverrideRequiredCodeRule("bank statement override needs a value");
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
