package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalSegmentRequiredCodeRule rule = new RenewalSegmentRequiredCodeRule("renewal segment needs a value");
        RenewalSegment item = RenewalSegments.newRenewalSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
