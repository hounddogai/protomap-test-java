package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredAmortizationSnapshotRequiredNameRule rule = new TieredAmortizationSnapshotRequiredNameRule("tiered amortization snapshot needs a value");
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
