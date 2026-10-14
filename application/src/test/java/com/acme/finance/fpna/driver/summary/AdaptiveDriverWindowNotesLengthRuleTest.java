package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        AdaptiveDriverWindowNotesLengthRule rule = new AdaptiveDriverWindowNotesLengthRule(3600);
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("x", "y");
        item.setNotes("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
