package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictFilingCheckpointRequiredCodeRule rule = new StrictFilingCheckpointRequiredCodeRule("strict filing checkpoint needs an entry");
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
