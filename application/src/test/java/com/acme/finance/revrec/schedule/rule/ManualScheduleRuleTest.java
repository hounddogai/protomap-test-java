package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleTest {
    @Test
    void startsInDraft() {
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        assertEquals(ManualScheduleRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        try {
            item.moveTo(ManualScheduleRuleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualScheduleRuleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        item.setStatus(ManualScheduleRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualScheduleRuleStatus.DRAFT), "move");
    }
}
