package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationWindowRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        PerformanceObligationWindowRequiredNotesRule rule = new PerformanceObligationWindowRequiredNotesRule("performance obligation window needs a value");
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
