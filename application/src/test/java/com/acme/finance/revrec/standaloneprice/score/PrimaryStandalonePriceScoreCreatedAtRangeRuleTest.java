package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PrimaryStandalonePriceScoreCreatedAtRangeRule rule = new PrimaryStandalonePriceScoreCreatedAtRangeRule(120, 86400);
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
