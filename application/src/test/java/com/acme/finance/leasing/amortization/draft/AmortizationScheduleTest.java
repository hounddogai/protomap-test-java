package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationScheduleTest {
    @Test
    void startsInPlanned() {
        AmortizationSchedule item = AmortizationSchedules.newAmortizationSchedule("code-723", "title-22");
        assertEquals(AmortizationScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AmortizationSchedule item = AmortizationSchedules.newAmortizationSchedule("code-723", "title-22");
        try {
            item.moveTo(AmortizationScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AmortizationSchedule item = AmortizationSchedules.newAmortizationSchedule("code-723", "title-22");
        item.setStatus(AmortizationScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationScheduleStatus.PLANNED), "move");
    }
}
