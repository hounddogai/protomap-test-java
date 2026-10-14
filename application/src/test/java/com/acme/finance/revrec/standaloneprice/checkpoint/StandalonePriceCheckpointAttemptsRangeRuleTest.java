package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        StandalonePriceCheckpointAttemptsRangeRule rule = new StandalonePriceCheckpointAttemptsRangeRule(16, 86400);
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
