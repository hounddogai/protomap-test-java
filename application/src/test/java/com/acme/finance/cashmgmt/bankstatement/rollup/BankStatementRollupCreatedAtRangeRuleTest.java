package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRollupCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        BankStatementRollupCreatedAtRangeRule rule = new BankStatementRollupCreatedAtRangeRule(1000, 86400);
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
