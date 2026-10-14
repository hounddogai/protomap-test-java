package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCheckpointScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        NavCheckpointScoreRangeRule rule = new NavCheckpointScoreRangeRule(6.7, 2900.7);
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("x", "y");
        item.setScore(2902.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
