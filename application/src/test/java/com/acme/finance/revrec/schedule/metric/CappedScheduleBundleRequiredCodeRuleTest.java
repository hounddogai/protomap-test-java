package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedScheduleBundleRequiredCodeRule rule = new CappedScheduleBundleRequiredCodeRule("capped schedule bundle needs a value");
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
