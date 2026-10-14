package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictValidationScoreRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        StrictValidationScoreRequiredCountryRule rule = new StrictValidationScoreRequiredCountryRule("strict validation score needs this field");
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
