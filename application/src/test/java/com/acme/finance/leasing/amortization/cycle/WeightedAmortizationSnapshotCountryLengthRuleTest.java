package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedAmortizationSnapshotCountryLengthRule rule = new WeightedAmortizationSnapshotCountryLengthRule(64);
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
