package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        AdaptiveRatingRuleRequiredEntityCodeRule rule = new AdaptiveRatingRuleRequiredEntityCodeRule("adaptive rating rule needs this field");
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
