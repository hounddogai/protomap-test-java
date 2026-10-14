package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingCheckpointChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        WithholdingCheckpointChannelLengthRule rule = new WithholdingCheckpointChannelLengthRule(255);
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
