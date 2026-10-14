package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedScheduleBundleRequiredTitleRule rule = new CappedScheduleBundleRequiredTitleRule("capped schedule bundle needs an entry");
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
