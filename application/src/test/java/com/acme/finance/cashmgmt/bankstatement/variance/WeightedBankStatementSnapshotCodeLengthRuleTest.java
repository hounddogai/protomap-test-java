package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedBankStatementSnapshotCodeLengthRule rule = new WeightedBankStatementSnapshotCodeLengthRule(255);
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
