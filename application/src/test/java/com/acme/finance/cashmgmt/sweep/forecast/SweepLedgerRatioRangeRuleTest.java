package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepLedgerRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        SweepLedgerRatioRangeRule rule = new SweepLedgerRatioRangeRule(8.5, 1149.0);
        SweepLedger item = SweepLedgers.newSweepLedger("x", "y");
        item.setRatio(1150.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
