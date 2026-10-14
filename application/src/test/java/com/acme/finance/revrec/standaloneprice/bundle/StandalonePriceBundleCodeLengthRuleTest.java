package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceBundleCodeLengthRule rule = new StandalonePriceBundleCodeLengthRule(1000);
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
