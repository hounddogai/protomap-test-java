package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceScheduleTest {
    @Test
    void startsInCreated() {
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("code-544", "title-493");
        assertEquals(StandalonePriceScheduleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("code-544", "title-493");
        try {
            item.moveTo(StandalonePriceScheduleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceScheduleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("code-544", "title-493");
        item.setStatus(StandalonePriceScheduleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceScheduleStatus.CREATED), "move");
    }
}
