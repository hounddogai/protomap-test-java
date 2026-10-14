package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AdaptiveScheduleVarianceRequiredNotesRule rule = new AdaptiveScheduleVarianceRequiredNotesRule("adaptive schedule variance needs this field");
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
