package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseCheckpointDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        RightOfUseCheckpointDescriptionLengthRule rule = new RightOfUseCheckpointDescriptionLengthRule(80);
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
