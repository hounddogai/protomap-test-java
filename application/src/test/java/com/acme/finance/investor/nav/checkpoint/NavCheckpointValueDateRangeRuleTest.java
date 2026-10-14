package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCheckpointValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        NavCheckpointValueDateRangeRule rule = new NavCheckpointValueDateRangeRule(32, 32);
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("x", "y");
        item.setValueDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
