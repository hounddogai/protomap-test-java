package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        CappedEliminationCheckpointExposureRangeRule rule = new CappedEliminationCheckpointExposureRangeRule(1.3, 3318.2);
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("x", "y");
        item.setExposure(3319.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
