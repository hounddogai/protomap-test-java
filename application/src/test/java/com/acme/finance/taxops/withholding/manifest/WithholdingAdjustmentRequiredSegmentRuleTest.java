package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingAdjustmentRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        WithholdingAdjustmentRequiredSegmentRule rule = new WithholdingAdjustmentRequiredSegmentRule("withholding adjustment needs an entry");
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
