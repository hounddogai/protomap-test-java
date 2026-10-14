package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseVarianceRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        PeriodCloseVarianceRequiredSegmentRule rule = new PeriodCloseVarianceRequiredSegmentRule("period close variance needs this field");
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
