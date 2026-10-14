package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScheduleTest {
    @Test
    void startsInProposed() {
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        assertEquals(WithholdingScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        try {
            item.moveTo(WithholdingScheduleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingScheduleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        item.setStatus(WithholdingScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingScheduleStatus.PROPOSED), "move");
    }
}
