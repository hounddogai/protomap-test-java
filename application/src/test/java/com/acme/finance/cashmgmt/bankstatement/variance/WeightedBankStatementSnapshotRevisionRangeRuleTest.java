package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        WeightedBankStatementSnapshotRevisionRangeRule rule = new WeightedBankStatementSnapshotRevisionRangeRule(64, 1000);
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
