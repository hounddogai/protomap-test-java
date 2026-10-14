package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        WeightedBankStatementSnapshotCounterpartyLengthRule rule = new WeightedBankStatementSnapshotCounterpartyLengthRule(3600);
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("x", "y");
        item.setCounterparty("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
