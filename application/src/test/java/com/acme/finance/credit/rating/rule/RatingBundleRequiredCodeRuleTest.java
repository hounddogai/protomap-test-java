package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingBundleRequiredCodeRule rule = new RatingBundleRequiredCodeRule("rating bundle needs a value");
        RatingBundle item = RatingBundles.newRatingBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
