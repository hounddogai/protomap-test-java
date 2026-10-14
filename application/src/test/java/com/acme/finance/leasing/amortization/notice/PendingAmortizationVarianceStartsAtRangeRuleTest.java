package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAmortizationVarianceStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PendingAmortizationVarianceStartsAtRangeRule rule = new PendingAmortizationVarianceStartsAtRangeRule(16, 32);
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("x", "y");
        item.setStartsAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
