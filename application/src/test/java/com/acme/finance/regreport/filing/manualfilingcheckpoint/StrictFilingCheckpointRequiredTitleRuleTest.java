package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictFilingCheckpointRequiredTitleRule rule = new StrictFilingCheckpointRequiredTitleRule("strict filing checkpoint needs a value");
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
