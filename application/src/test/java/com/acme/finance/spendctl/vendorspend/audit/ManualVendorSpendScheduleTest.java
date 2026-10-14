package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleTest {
    @Test
    void startsInNew() {
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("code-337", "title-791");
        assertEquals(ManualVendorSpendScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("code-337", "title-791");
        try {
            item.moveTo(ManualVendorSpendScheduleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualVendorSpendScheduleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("code-337", "title-791");
        item.setStatus(ManualVendorSpendScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualVendorSpendScheduleStatus.NEW), "move");
    }
}
