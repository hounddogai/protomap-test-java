package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSegmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RenewalSegmentRequiredTitleRule rule = new RenewalSegmentRequiredTitleRule("renewal segment needs this field");
        RenewalSegment item = RenewalSegments.newRenewalSegment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
