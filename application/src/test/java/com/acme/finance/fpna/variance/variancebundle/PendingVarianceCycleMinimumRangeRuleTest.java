package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PendingVarianceCycleMinimumRangeRule rule = new PendingVarianceCycleMinimumRangeRule(6.0, 790.6);
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("x", "y");
        item.setMinimum(792.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
