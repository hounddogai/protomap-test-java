package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseSegmentRequiredCodeRule rule = new PeriodCloseSegmentRequiredCodeRule("period close segment needs a value");
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
