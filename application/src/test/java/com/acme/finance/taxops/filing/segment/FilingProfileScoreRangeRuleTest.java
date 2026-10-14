package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingProfileScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        FilingProfileScoreRangeRule rule = new FilingProfileScoreRangeRule(3.9, 1967.6);
        FilingProfile item = FilingProfiles.newFilingProfile("x", "y");
        item.setScore(1969.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
