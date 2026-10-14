package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseSegmentCodeLengthRule rule = new PeriodCloseSegmentCodeLengthRule(3600);
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
