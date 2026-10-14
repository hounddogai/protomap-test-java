package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackRightOfUseSegmentLabelLengthRule rule = new FallbackRightOfUseSegmentLabelLengthRule(32);
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
