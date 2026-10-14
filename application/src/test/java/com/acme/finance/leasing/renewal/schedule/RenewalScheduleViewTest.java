package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        RenewalScheduleView view = RenewalScheduleViews.toRenewalScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalScheduleViews.toRenewalScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
