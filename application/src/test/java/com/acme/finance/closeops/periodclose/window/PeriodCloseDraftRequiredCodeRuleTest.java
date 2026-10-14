package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseDraftRequiredCodeRule rule = new PeriodCloseDraftRequiredCodeRule("period close draft needs this field");
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
