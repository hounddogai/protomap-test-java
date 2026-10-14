package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        StandalonePriceCheckpointContactEmailLengthRule rule = new StandalonePriceCheckpointContactEmailLengthRule(1000);
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
