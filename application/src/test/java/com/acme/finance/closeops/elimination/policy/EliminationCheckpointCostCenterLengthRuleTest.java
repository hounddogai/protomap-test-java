package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationCheckpointCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        EliminationCheckpointCostCenterLengthRule rule = new EliminationCheckpointCostCenterLengthRule(80);
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("x", "y");
        item.setCostCenter("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
