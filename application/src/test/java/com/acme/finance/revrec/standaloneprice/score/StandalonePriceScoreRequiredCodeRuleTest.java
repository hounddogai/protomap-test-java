package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceScoreRequiredCodeRule rule = new StandalonePriceScoreRequiredCodeRule("standalone price score needs this field");
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
