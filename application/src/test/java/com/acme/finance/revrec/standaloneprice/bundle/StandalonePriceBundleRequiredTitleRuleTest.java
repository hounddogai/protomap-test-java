package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StandalonePriceBundleRequiredTitleRule rule = new StandalonePriceBundleRequiredTitleRule("standalone price bundle needs a value");
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
