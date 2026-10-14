package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScheduleRuleTest {
    @Test
    void startsInCreated() {
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("code-827", "name-539");
        assertEquals(ScheduledScheduleRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("code-827", "name-539");
        try {
            item.moveTo(ScheduledScheduleRuleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledScheduleRuleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("code-827", "name-539");
        item.setStatus(ScheduledScheduleRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledScheduleRuleStatus.CREATED), "move");
    }
}
