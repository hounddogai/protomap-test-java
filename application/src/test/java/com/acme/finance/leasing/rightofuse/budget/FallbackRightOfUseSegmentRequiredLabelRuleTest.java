package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackRightOfUseSegmentRequiredLabelRule rule = new FallbackRightOfUseSegmentRequiredLabelRule("fallback right of use segment needs a value");
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
