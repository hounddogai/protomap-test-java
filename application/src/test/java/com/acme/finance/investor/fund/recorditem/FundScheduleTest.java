package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScheduleTest {
    @Test
    void startsInRequested() {
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        assertEquals(FundScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        try {
            item.moveTo(FundScheduleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundScheduleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        item.setStatus(FundScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundScheduleStatus.REQUESTED), "move");
    }
}
