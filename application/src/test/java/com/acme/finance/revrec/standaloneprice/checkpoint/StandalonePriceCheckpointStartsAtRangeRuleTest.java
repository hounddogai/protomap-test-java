package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        StandalonePriceCheckpointStartsAtRangeRule rule = new StandalonePriceCheckpointStartsAtRangeRule(32, 120);
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
