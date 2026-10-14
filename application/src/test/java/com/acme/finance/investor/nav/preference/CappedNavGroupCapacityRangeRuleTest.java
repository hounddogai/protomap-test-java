package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedNavGroupCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        CappedNavGroupCapacityRangeRule rule = new CappedNavGroupCapacityRangeRule(64, 3600);
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
