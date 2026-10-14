package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledCashPositionBundleRequiredTitleRule rule = new ScheduledCashPositionBundleRequiredTitleRule("scheduled cash position bundle needs an entry");
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
