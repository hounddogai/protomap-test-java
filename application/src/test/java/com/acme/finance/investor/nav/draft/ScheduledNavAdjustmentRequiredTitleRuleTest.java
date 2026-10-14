package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledNavAdjustmentRequiredTitleRule rule = new ScheduledNavAdjustmentRequiredTitleRule("scheduled nav adjustment needs an entry");
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
