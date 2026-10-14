package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StandalonePriceScoreRequiredTitleRule rule = new StandalonePriceScoreRequiredTitleRule("standalone price score needs an entry");
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
