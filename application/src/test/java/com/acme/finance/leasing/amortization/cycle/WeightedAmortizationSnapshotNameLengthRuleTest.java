package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedAmortizationSnapshotNameLengthRule rule = new WeightedAmortizationSnapshotNameLengthRule(3600);
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
