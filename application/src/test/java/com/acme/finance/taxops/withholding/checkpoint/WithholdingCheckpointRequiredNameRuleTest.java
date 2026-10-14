package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingCheckpointRequiredNameRule rule = new WithholdingCheckpointRequiredNameRule("withholding checkpoint needs a value");
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
