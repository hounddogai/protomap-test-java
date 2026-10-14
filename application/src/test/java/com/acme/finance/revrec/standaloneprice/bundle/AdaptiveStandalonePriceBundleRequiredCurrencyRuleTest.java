package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        AdaptiveStandalonePriceBundleRequiredCurrencyRule rule = new AdaptiveStandalonePriceBundleRequiredCurrencyRule("adaptive standalone price bundle needs an entry");
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
