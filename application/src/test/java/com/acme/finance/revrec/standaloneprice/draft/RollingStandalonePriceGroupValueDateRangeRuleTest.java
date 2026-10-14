package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        RollingStandalonePriceGroupValueDateRangeRule rule = new RollingStandalonePriceGroupValueDateRangeRule(120, 86400);
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
