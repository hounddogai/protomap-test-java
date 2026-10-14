package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingScoreRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        FilingScoreRequiredNotesRule rule = new FilingScoreRequiredNotesRule("filing score needs a value");
        FilingScore item = FilingScores.newFilingScore("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
