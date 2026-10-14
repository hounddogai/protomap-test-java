package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        GlobalLeaseScheduleView view = GlobalLeaseScheduleViews.toGlobalLeaseScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalLeaseScheduleViews.toGlobalLeaseScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
