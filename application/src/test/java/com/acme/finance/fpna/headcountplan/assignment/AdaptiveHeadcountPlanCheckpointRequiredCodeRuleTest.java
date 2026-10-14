package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveHeadcountPlanCheckpointRequiredCodeRule rule = new AdaptiveHeadcountPlanCheckpointRequiredCodeRule("adaptive headcount plan checkpoint needs an entry");
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
