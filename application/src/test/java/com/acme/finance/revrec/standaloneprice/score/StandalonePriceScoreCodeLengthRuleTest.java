package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceScoreCodeLengthRule rule = new StandalonePriceScoreCodeLengthRule(3600);
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
