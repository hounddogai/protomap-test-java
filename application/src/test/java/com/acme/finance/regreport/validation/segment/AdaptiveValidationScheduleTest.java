package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveValidationScheduleTest {
    @Test
    void startsInPlanned() {
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("code-761", "label-315");
        assertEquals(AdaptiveValidationScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("code-761", "label-315");
        try {
            item.moveTo(AdaptiveValidationScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveValidationScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("code-761", "label-315");
        item.setStatus(AdaptiveValidationScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveValidationScheduleStatus.PLANNED), "move");
    }
}
