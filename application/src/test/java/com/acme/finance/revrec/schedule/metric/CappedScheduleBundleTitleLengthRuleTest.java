package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedScheduleBundleTitleLengthRule rule = new CappedScheduleBundleTitleLengthRule(86400);
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
