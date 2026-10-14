package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRenewalVarianceWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LenientRenewalVarianceWeightRangeRule rule = new LenientRenewalVarianceWeightRangeRule(5.3, 978.2);
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("x", "y");
        item.setWeight(979.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
