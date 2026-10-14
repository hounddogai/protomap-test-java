package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallOverrideRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        CapitalCallOverrideRequiredReviewerRule rule = new CapitalCallOverrideRequiredReviewerRule("capital call override needs a value");
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
