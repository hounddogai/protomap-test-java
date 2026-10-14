package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalLimitBreachSegmentRequiredCodeRule rule = new SeasonalLimitBreachSegmentRequiredCodeRule("seasonal limit breach segment needs this field");
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
