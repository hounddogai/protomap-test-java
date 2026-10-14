package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictValidationScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictValidationScoreRequiredCodeRule rule = new StrictValidationScoreRequiredCodeRule("strict validation score needs an entry");
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
