package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NavCheckpointLabelLengthRule rule = new NavCheckpointLabelLengthRule(80);
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
