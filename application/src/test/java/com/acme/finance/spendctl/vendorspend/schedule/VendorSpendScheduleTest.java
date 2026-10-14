package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleTest {
    @Test
    void startsInNew() {
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        assertEquals(VendorSpendScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        try {
            item.moveTo(VendorSpendScheduleStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendScheduleStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        item.setStatus(VendorSpendScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendScheduleStatus.NEW), "move");
    }
}
