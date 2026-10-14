package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SchedulePolicyTest {
    @Test
    void startsInProposed() {
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("code-379", "name-862");
        assertEquals(SchedulePolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("code-379", "name-862");
        try {
            item.moveTo(SchedulePolicyStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SchedulePolicyStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("code-379", "name-862");
        item.setStatus(SchedulePolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SchedulePolicyStatus.PROPOSED), "move");
    }
}
