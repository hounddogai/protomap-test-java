package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedBillingSegmentCountryLengthRule rule = new WeightedBillingSegmentCountryLengthRule(1000);
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
