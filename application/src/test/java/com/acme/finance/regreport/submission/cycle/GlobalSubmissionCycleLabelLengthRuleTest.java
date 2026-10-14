package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalSubmissionCycleLabelLengthRule rule = new GlobalSubmissionCycleLabelLengthRule(16);
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
