package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RollingStandalonePriceGroupCeilingRangeRule rule = new RollingStandalonePriceGroupCeilingRangeRule(1.8, 1095.6);
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("x", "y");
        item.setCeiling(1097.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
