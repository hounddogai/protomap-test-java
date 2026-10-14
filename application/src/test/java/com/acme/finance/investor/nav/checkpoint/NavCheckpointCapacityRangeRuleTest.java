package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCheckpointCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        NavCheckpointCapacityRangeRule rule = new NavCheckpointCapacityRangeRule(32, 80);
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
