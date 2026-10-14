package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PeriodCloseDraftRequiredLabelRule rule = new PeriodCloseDraftRequiredLabelRule("period close draft needs an entry");
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
