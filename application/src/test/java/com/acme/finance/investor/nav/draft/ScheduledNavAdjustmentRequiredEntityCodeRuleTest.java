package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ScheduledNavAdjustmentRequiredEntityCodeRule rule = new ScheduledNavAdjustmentRequiredEntityCodeRule("scheduled nav adjustment needs this field");
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
