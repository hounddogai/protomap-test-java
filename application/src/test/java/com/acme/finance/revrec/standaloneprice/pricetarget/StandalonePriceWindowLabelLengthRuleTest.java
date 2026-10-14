package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StandalonePriceWindowLabelLengthRule rule = new StandalonePriceWindowLabelLengthRule(16);
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
