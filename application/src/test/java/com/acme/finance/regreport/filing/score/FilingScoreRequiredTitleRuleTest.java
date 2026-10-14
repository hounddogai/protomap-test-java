package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingScoreRequiredTitleRule rule = new FilingScoreRequiredTitleRule("filing score needs an entry");
        FilingScore item = FilingScores.newFilingScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
