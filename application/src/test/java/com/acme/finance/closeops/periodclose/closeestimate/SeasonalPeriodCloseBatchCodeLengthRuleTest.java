package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalPeriodCloseBatchCodeLengthRule rule = new SeasonalPeriodCloseBatchCodeLengthRule(86400);
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
