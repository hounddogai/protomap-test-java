package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        StrictFilingCheckpointCapacityRangeRule rule = new StrictFilingCheckpointCapacityRangeRule(120, 255);
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
