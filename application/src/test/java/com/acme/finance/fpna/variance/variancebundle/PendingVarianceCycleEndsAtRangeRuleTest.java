package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PendingVarianceCycleEndsAtRangeRule rule = new PendingVarianceCycleEndsAtRangeRule(64, 255);
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
