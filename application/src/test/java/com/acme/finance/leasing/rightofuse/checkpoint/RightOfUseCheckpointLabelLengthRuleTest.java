package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RightOfUseCheckpointLabelLengthRule rule = new RightOfUseCheckpointLabelLengthRule(1000);
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
