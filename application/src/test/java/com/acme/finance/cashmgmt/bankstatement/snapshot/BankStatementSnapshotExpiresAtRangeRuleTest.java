package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        BankStatementSnapshotExpiresAtRangeRule rule = new BankStatementSnapshotExpiresAtRangeRule(120, 1000);
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
