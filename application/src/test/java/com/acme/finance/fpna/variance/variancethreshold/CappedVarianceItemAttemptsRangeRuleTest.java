package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedVarianceItemAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CappedVarianceItemAttemptsRangeRule rule = new CappedVarianceItemAttemptsRangeRule(255, 255);
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
