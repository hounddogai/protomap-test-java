package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionSegmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ProvisionSegmentWeightRangeRule rule = new ProvisionSegmentWeightRangeRule(2.5, 4121.6);
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("x", "y");
        item.setWeight(4123.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
