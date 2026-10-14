package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleRuleTest {
    @Test
    void startsInCreated() {
        ScheduleRule item = ScheduleRules.newScheduleRule("code-814", "title-36");
        assertEquals(ScheduleRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduleRule item = ScheduleRules.newScheduleRule("code-814", "title-36");
        try {
            item.moveTo(ScheduleRuleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleRuleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleRule item = ScheduleRules.newScheduleRule("code-814", "title-36");
        item.setStatus(ScheduleRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleRuleStatus.CREATED), "move");
    }
}
