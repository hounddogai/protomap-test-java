package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RightOfUseCheckpointRequiredLabelRule rule = new RightOfUseCheckpointRequiredLabelRule("right of use checkpoint needs an entry");
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
