package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        WeightedBillingSegmentRequiredCountryRule rule = new WeightedBillingSegmentRequiredCountryRule("weighted billing segment needs this field");
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
