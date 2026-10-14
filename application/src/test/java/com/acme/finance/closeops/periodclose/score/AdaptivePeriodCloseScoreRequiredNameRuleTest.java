package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptivePeriodCloseScoreRequiredNameRule rule = new AdaptivePeriodCloseScoreRequiredNameRule("adaptive period close score needs a value");
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
