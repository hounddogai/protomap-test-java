package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingCheckpointRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        WithholdingCheckpointRequiredChannelRule rule = new WithholdingCheckpointRequiredChannelRule("withholding checkpoint needs this field");
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
