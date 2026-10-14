package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantCheckpointSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CovenantCheckpointSegmentLengthRule rule = new CovenantCheckpointSegmentLengthRule(86400);
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
