package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        LeaseScheduleView view = LeaseScheduleViews.toLeaseScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseScheduleViews.toLeaseScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
