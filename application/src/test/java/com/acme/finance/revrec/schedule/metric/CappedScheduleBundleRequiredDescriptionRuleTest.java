package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        CappedScheduleBundleRequiredDescriptionRule rule = new CappedScheduleBundleRequiredDescriptionRule("capped schedule bundle needs this field");
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
