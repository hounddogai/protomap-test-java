package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        WeightedWithholdingBundleRequiredChannelRule rule = new WeightedWithholdingBundleRequiredChannelRule("weighted withholding bundle needs a value");
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
