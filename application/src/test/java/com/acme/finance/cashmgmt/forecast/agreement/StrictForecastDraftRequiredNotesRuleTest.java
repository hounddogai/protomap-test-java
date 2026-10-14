package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastDraftRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        StrictForecastDraftRequiredNotesRule rule = new StrictForecastDraftRequiredNotesRule("strict forecast draft needs this field");
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
