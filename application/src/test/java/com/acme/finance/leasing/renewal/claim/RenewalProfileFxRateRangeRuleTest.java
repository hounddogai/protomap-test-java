package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProfileFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RenewalProfileFxRateRangeRule rule = new RenewalProfileFxRateRangeRule(6.5, 1488.4);
        RenewalProfile item = RenewalProfiles.newRenewalProfile("x", "y");
        item.setFxRate(1489.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
