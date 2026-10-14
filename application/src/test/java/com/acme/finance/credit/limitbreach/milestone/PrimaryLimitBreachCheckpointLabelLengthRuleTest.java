package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryLimitBreachCheckpointLabelLengthRule rule = new PrimaryLimitBreachCheckpointLabelLengthRule(80);
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
