package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        ScheduledLeaseScheduleView view = ScheduledLeaseScheduleViews.toScheduledLeaseScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledLeaseScheduleViews.toScheduledLeaseScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
