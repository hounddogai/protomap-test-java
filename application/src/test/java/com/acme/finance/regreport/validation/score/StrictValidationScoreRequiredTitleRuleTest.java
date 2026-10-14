package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictValidationScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictValidationScoreRequiredTitleRule rule = new StrictValidationScoreRequiredTitleRule("strict validation score needs this field");
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
