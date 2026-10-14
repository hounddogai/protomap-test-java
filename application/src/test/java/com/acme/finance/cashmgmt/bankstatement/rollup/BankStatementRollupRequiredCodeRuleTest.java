package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementRollupRequiredCodeRule rule = new BankStatementRollupRequiredCodeRule("bank statement rollup needs an entry");
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
