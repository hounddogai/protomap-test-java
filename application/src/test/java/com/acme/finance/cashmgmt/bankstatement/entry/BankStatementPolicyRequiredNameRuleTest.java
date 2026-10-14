package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BankStatementPolicyRequiredNameRule rule = new BankStatementPolicyRequiredNameRule("bank statement policy needs an entry");
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
