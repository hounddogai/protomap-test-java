package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        BankStatementSnapshotPriorityRangeRule rule = new BankStatementSnapshotPriorityRangeRule(64, 3600);
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
