package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        StatutoryReturnCheckpointCeilingRangeRule rule = new StatutoryReturnCheckpointCeilingRangeRule(4.7, 4761.3);
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("x", "y");
        item.setCeiling(4762.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
