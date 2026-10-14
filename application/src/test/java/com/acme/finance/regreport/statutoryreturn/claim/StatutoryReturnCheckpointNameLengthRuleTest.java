package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StatutoryReturnCheckpointNameLengthRule rule = new StatutoryReturnCheckpointNameLengthRule(255);
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
