package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PrimaryStandalonePriceScoreQuantityRangeRule rule = new PrimaryStandalonePriceScoreQuantityRangeRule(1000, 1000);
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
