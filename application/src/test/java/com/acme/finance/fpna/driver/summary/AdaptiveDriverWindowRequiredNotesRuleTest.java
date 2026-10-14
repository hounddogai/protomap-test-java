package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AdaptiveDriverWindowRequiredNotesRule rule = new AdaptiveDriverWindowRequiredNotesRule("adaptive driver window needs this field");
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
