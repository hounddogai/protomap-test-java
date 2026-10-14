package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AdaptiveRatingRuleEntityCodeLengthRule rule = new AdaptiveRatingRuleEntityCodeLengthRule(3600);
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
