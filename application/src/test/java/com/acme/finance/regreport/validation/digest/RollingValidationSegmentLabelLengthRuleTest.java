package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingValidationSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingValidationSegmentLabelLengthRule rule = new RollingValidationSegmentLabelLengthRule(80);
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
