package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RatingBundleNameLengthRule rule = new RatingBundleNameLengthRule(32);
        RatingBundle item = RatingBundles.newRatingBundle("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
