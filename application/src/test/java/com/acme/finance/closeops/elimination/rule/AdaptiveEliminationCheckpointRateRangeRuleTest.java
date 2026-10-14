package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        AdaptiveEliminationCheckpointRateRangeRule rule = new AdaptiveEliminationCheckpointRateRangeRule(0.5, 948.4);
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("x", "y");
        item.setRate(949.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
