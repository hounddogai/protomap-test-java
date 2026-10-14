package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureBundleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TieredExposureBundleChannelLengthRule rule = new TieredExposureBundleChannelLengthRule(86400);
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
