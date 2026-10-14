package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceWindowRequiredCodeRule rule = new StandalonePriceWindowRequiredCodeRule("standalone price window needs a value");
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
