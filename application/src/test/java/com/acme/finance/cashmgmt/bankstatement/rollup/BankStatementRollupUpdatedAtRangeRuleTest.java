package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRollupUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        BankStatementRollupUpdatedAtRangeRule rule = new BankStatementRollupUpdatedAtRangeRule(16, 80);
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
