package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PendingHeadcountPlanCheckpointLocaleLengthRule rule = new PendingHeadcountPlanCheckpointLocaleLengthRule(1000);
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("x", "y");
        item.setLocale("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
