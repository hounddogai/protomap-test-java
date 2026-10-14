package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveStandalonePriceBundleRequiredLabelRule rule = new AdaptiveStandalonePriceBundleRequiredLabelRule("adaptive standalone price bundle needs an entry");
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
