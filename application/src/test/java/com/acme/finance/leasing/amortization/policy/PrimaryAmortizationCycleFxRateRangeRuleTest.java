package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PrimaryAmortizationCycleFxRateRangeRule rule = new PrimaryAmortizationCycleFxRateRangeRule(4.5, 2785.8);
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("x", "y");
        item.setFxRate(2787.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
