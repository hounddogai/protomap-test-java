package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementSnapshotRequiredCodeRule rule = new BankStatementSnapshotRequiredCodeRule("bank statement snapshot needs an entry");
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
