package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        SeasonalPeriodCloseBatchRequiredSegmentRule rule = new SeasonalPeriodCloseBatchRequiredSegmentRule("seasonal period close batch needs this field");
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
