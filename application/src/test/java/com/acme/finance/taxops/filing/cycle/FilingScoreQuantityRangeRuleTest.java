package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingScoreQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingScoreQuantityRangeRule rule = new FilingScoreQuantityRangeRule(32, 255);
        FilingScore item = FilingScores.newFilingScore("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
