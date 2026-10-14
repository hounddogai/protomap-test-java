package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalStandalonePriceVarianceLabelLengthRule rule = new GlobalStandalonePriceVarianceLabelLengthRule(255);
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
