package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotScheduleTest {
    @Test
    void startsInProposed() {
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("code-903", "label-44");
        assertEquals(TaxLotScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("code-903", "label-44");
        try {
            item.moveTo(TaxLotScheduleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotScheduleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("code-903", "label-44");
        item.setStatus(TaxLotScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotScheduleStatus.PROPOSED), "move");
    }
}
