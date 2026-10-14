package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationCheckpointCodeLengthRule rule = new EliminationCheckpointCodeLengthRule(120);
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
