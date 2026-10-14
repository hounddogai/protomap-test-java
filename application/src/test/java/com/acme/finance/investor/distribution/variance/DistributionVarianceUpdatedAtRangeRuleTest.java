package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionVarianceUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        DistributionVarianceUpdatedAtRangeRule rule = new DistributionVarianceUpdatedAtRangeRule(16, 120);
        DistributionVariance item = DistributionVariances.newDistributionVariance("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
