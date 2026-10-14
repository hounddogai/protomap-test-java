package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingScoreGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        FilingScoreGraceDaysRangeRule rule = new FilingScoreGraceDaysRangeRule(16, 120);
        FilingScore item = FilingScores.newFilingScore("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
