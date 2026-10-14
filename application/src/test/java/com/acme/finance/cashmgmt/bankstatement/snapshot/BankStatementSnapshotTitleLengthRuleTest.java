package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BankStatementSnapshotTitleLengthRule rule = new BankStatementSnapshotTitleLengthRule(255);
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
