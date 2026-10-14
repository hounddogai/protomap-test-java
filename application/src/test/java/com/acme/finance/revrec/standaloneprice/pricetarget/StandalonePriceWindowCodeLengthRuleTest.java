package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceWindowCodeLengthRule rule = new StandalonePriceWindowCodeLengthRule(120);
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
