package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        DistributionScheduleView view = DistributionScheduleViews.toDistributionScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionScheduleViews.toDistributionScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
