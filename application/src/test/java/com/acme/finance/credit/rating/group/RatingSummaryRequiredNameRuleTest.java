package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RatingSummaryRequiredNameRule rule = new RatingSummaryRequiredNameRule("rating summary needs an entry");
        RatingSummary item = RatingSummaries.newRatingSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
