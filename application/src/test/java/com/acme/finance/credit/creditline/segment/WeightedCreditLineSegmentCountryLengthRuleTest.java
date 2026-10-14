package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineSegmentCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedCreditLineSegmentCountryLengthRule rule = new WeightedCreditLineSegmentCountryLengthRule(86400);
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("x", "y");
        item.setCountry("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
