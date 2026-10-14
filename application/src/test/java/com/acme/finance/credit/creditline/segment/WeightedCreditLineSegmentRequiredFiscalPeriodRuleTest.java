package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineSegmentRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        WeightedCreditLineSegmentRequiredFiscalPeriodRule rule = new WeightedCreditLineSegmentRequiredFiscalPeriodRule("weighted credit line segment needs this field");
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
