package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitScheduleTest {
    @Test
    void startsInProposed() {
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        assertEquals(SpendLimitScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        try {
            item.moveTo(SpendLimitScheduleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitScheduleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        item.setStatus(SpendLimitScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitScheduleStatus.PROPOSED), "move");
    }
}
