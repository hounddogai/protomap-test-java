package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        AdaptiveHeadcountPlanCheckpointRequiredCurrencyRule rule = new AdaptiveHeadcountPlanCheckpointRequiredCurrencyRule(
                "adaptive headcount plan checkpoint needs this field");
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
