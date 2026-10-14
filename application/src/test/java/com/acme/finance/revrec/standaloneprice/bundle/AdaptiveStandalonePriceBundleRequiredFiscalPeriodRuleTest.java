package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        AdaptiveStandalonePriceBundleRequiredFiscalPeriodRule rule = new AdaptiveStandalonePriceBundleRequiredFiscalPeriodRule(
                "adaptive standalone price bundle needs this field");
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
