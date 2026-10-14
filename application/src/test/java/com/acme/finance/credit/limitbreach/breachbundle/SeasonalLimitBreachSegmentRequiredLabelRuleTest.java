package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalLimitBreachSegmentRequiredLabelRule rule = new SeasonalLimitBreachSegmentRequiredLabelRule("seasonal limit breach segment needs this field");
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
