package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackRightOfUseSegmentRequiredNameRule rule = new FallbackRightOfUseSegmentRequiredNameRule("fallback right of use segment needs an entry");
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
