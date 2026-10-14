package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRenewalVarianceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LenientRenewalVarianceRequiredRegionRule rule = new LenientRenewalVarianceRequiredRegionRule("lenient renewal variance needs an entry");
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
