package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingSegmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        RegionalBillingSegmentRequiredLocaleRule rule = new RegionalBillingSegmentRequiredLocaleRule("regional billing segment needs this field");
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
