package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationCheckpointPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        EliminationCheckpointPrincipalRangeRule rule = new EliminationCheckpointPrincipalRangeRule(7.3, 4675.9);
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("x", "y");
        item.setPrincipal(4677.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
