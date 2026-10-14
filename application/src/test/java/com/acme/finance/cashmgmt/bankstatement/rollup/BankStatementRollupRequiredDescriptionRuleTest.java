package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRollupRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        BankStatementRollupRequiredDescriptionRule rule = new BankStatementRollupRequiredDescriptionRule("bank statement rollup needs this field");
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
