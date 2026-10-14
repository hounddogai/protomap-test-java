package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("code-793", "label-373");
        SeasonalLeaseScheduleView view = SeasonalLeaseScheduleViews.toSeasonalLeaseScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalLeaseScheduleViews.toSeasonalLeaseScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
