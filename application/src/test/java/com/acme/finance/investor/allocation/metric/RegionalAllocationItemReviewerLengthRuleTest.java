package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RegionalAllocationItemReviewerLengthRule rule = new RegionalAllocationItemReviewerLengthRule(80);
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("x", "y");
        item.setReviewer("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
