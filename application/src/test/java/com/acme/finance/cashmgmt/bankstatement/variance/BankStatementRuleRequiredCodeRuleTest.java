package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementRuleRequiredCodeRule rule = new BankStatementRuleRequiredCodeRule("bank statement rule needs this field");
        BankStatementRule item = BankStatementRules.newBankStatementRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
