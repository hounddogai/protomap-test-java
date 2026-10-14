package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        AdaptiveEliminationCheckpointOwnerIdLengthRule rule = new AdaptiveEliminationCheckpointOwnerIdLengthRule(255);
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
