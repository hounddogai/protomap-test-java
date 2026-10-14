package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepCycleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TieredSweepCycleTaxRateRangeRule rule = new TieredSweepCycleTaxRateRangeRule(6.2, 949.5);
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("x", "y");
        item.setTaxRate(951.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
