package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnScoreRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LegacyStatutoryReturnScoreRequiredCostCenterRule rule = new LegacyStatutoryReturnScoreRequiredCostCenterRule("legacy statutory return score needs a value");
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
