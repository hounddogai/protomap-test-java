package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictFilingCheckpointRequiredNameRule rule = new StrictFilingCheckpointRequiredNameRule("strict filing checkpoint needs a value");
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
