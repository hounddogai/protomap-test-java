package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        VendorSpendScheduleView view = VendorSpendScheduleViews.toVendorSpendScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendScheduleViews.toVendorSpendScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
