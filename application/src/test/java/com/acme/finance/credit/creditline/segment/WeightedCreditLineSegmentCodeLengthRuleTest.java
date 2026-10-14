package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedCreditLineSegmentCodeLengthRule rule = new WeightedCreditLineSegmentCodeLengthRule(80);
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
