package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AdaptiveHeadcountPlanCheckpointFxRateRangeRule rule = new AdaptiveHeadcountPlanCheckpointFxRateRangeRule(9.1, 588.9);
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("x", "y");
        item.setFxRate(590.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
