package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictFilingCheckpointCodeLengthRule rule = new StrictFilingCheckpointCodeLengthRule(16);
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
