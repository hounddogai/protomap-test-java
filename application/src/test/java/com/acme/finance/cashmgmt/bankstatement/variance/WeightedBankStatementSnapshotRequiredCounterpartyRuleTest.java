package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        WeightedBankStatementSnapshotRequiredCounterpartyRule rule = new WeightedBankStatementSnapshotRequiredCounterpartyRule(
                "weighted bank statement snapshot needs this field");
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
