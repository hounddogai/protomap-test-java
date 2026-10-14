package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        PendingHeadcountPlanCheckpointRequiredLocaleRule rule = new PendingHeadcountPlanCheckpointRequiredLocaleRule(
                "pending headcount plan checkpoint needs this field");
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
