package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantCheckpointFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        CovenantCheckpointFloorValueRangeRule rule = new CovenantCheckpointFloorValueRangeRule(4.1, 2714.2);
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("x", "y");
        item.setFloorValue(2715.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
