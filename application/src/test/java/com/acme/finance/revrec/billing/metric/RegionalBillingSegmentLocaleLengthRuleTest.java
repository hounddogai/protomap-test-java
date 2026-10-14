package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingSegmentLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        RegionalBillingSegmentLocaleLengthRule rule = new RegionalBillingSegmentLocaleLengthRule(86400);
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("x", "y");
        item.setLocale("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
