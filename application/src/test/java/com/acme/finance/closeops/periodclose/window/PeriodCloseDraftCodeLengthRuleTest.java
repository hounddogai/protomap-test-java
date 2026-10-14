package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseDraftCodeLengthRule rule = new PeriodCloseDraftCodeLengthRule(3600);
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
