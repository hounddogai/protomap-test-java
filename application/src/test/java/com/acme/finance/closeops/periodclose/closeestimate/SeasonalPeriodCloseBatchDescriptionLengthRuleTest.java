package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        SeasonalPeriodCloseBatchDescriptionLengthRule rule = new SeasonalPeriodCloseBatchDescriptionLengthRule(80);
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
