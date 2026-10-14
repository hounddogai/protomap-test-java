package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        StandalonePriceWindowMarginRangeRule rule = new StandalonePriceWindowMarginRangeRule(1.1, 3242.2);
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("x", "y");
        item.setMargin(3243.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
