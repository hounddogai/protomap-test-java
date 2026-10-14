package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRuleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RatingRuleRequiredSummaryRule rule = new RatingRuleRequiredSummaryRule("rating rule needs an entry");
        RatingRule item = RatingRules.newRatingRule("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
