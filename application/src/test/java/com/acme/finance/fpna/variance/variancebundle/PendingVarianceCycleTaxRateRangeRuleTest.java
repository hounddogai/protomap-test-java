package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PendingVarianceCycleTaxRateRangeRule rule = new PendingVarianceCycleTaxRateRangeRule(7.2, 1018.0);
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("x", "y");
        item.setTaxRate(1019.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
