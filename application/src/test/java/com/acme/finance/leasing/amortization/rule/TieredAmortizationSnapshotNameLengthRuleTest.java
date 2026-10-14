package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredAmortizationSnapshotNameLengthRule rule = new TieredAmortizationSnapshotNameLengthRule(86400);
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
