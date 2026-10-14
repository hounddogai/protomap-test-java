package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationSegmentMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RollingValidationSegmentMaximumRangeRule rule = new RollingValidationSegmentMaximumRangeRule(1.0, 1929.2);
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("x", "y");
        item.setMaximum(1930.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
