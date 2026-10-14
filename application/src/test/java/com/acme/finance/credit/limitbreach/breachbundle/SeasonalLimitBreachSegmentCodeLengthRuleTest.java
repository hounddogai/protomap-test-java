package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalLimitBreachSegmentCodeLengthRule rule = new SeasonalLimitBreachSegmentCodeLengthRule(3600);
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
