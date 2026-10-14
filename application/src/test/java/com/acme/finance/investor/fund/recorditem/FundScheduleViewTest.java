package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        FundScheduleView view = FundScheduleViews.toFundScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundScheduleViews.toFundScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
