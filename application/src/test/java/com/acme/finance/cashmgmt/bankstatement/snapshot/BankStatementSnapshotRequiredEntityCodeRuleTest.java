package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BankStatementSnapshotRequiredEntityCodeRule rule = new BankStatementSnapshotRequiredEntityCodeRule("bank statement snapshot needs a value");
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
