package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceBaselineCodeLengthRule rule = new StandalonePriceBaselineCodeLengthRule(1000);
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
