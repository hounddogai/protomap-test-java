package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalWithholdingCheckpointRequiredTitleRule rule = new GlobalWithholdingCheckpointRequiredTitleRule("global withholding checkpoint needs an entry");
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
