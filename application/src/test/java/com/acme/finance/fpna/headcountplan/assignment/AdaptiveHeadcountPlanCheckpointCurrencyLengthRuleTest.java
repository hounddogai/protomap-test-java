package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        AdaptiveHeadcountPlanCheckpointCurrencyLengthRule rule = new AdaptiveHeadcountPlanCheckpointCurrencyLengthRule(16);
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("x", "y");
        item.setCurrency("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
