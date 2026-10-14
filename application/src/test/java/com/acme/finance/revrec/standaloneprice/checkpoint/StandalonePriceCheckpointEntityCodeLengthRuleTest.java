package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        StandalonePriceCheckpointEntityCodeLengthRule rule = new StandalonePriceCheckpointEntityCodeLengthRule(86400);
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("x", "y");
        item.setEntityCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
