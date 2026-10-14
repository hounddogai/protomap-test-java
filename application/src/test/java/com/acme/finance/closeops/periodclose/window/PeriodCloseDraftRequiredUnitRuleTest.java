package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PeriodCloseDraftRequiredUnitRule rule = new PeriodCloseDraftRequiredUnitRule("period close draft needs an entry");
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
