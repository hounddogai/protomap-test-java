package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualStatutoryReturnScoreRequiredLabelRule rule = new ManualStatutoryReturnScoreRequiredLabelRule("manual statutory return score needs this field");
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
