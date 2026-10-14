package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("code-337", "title-791");
        ManualVendorSpendScheduleView view = ManualVendorSpendScheduleViews.toManualVendorSpendScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualVendorSpendScheduleViews.toManualVendorSpendScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
