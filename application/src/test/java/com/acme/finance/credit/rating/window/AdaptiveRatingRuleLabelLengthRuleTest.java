package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveRatingRuleLabelLengthRule rule = new AdaptiveRatingRuleLabelLengthRule(32);
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
