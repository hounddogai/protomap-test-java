package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualMappingRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        AccrualMappingRequiredReviewerRule rule = new AccrualMappingRequiredReviewerRule("accrual mapping needs this field");
        AccrualMapping item = AccrualMappings.newAccrualMapping("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
