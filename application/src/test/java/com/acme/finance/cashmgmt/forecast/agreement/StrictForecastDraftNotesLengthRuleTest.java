package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastDraftNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        StrictForecastDraftNotesLengthRule rule = new StrictForecastDraftNotesLengthRule(64);
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
