package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePriceCheckpointNameLengthRule rule = new StandalonePriceCheckpointNameLengthRule(80);
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
