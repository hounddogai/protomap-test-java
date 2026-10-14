package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRuleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        BankStatementRuleRequiredExternalRefRule rule = new BankStatementRuleRequiredExternalRefRule("bank statement rule needs a value");
        BankStatementRule item = BankStatementRules.newBankStatementRule("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
