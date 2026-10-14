package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceScorePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        StandalonePriceScorePrincipalRangeRule rule = new StandalonePriceScorePrincipalRangeRule(8.4, 214.6);
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("x", "y");
        item.setPrincipal(216.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
