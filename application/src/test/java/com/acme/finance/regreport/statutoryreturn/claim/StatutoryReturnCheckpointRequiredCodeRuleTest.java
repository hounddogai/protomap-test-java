package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnCheckpointRequiredCodeRule rule = new StatutoryReturnCheckpointRequiredCodeRule("statutory return checkpoint needs a value");
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
