package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PeriodCloseDraftLabelLengthRule rule = new PeriodCloseDraftLabelLengthRule(86400);
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
