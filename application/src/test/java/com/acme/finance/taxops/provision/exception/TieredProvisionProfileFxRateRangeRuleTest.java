package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        TieredProvisionProfileFxRateRangeRule rule = new TieredProvisionProfileFxRateRangeRule(8.9, 123.5);
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("x", "y");
        item.setFxRate(125.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
