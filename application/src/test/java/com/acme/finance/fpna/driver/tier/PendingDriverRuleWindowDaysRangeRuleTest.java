package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDriverRuleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PendingDriverRuleWindowDaysRangeRule rule = new PendingDriverRuleWindowDaysRangeRule(32, 120);
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
