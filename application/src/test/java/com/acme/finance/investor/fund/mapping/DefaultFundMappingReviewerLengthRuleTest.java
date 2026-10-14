package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultFundMappingReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        DefaultFundMappingReviewerLengthRule rule = new DefaultFundMappingReviewerLengthRule(32);
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
