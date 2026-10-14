package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceBundleRequiredCodeRule rule = new StandalonePriceBundleRequiredCodeRule("standalone price bundle needs an entry");
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
