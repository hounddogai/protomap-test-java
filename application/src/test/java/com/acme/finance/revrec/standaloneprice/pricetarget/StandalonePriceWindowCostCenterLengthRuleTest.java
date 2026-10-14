package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        StandalonePriceWindowCostCenterLengthRule rule = new StandalonePriceWindowCostCenterLengthRule(32);
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
