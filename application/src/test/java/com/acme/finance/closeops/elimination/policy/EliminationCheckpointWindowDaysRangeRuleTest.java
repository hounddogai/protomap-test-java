package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationCheckpointWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        EliminationCheckpointWindowDaysRangeRule rule = new EliminationCheckpointWindowDaysRangeRule(1000, 3600);
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
