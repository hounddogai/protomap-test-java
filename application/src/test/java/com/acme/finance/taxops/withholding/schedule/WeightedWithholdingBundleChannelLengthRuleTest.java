package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        WeightedWithholdingBundleChannelLengthRule rule = new WeightedWithholdingBundleChannelLengthRule(86400);
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
