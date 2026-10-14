package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveEliminationCheckpointRequiredCodeRule rule = new AdaptiveEliminationCheckpointRequiredCodeRule("adaptive elimination checkpoint needs an entry");
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
