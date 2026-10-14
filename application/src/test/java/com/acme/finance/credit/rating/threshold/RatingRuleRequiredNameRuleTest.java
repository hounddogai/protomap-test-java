package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RatingRuleRequiredNameRule rule = new RatingRuleRequiredNameRule("rating rule needs this field");
        RatingRule item = RatingRules.newRatingRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
