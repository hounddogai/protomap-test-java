package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        WithholdingScheduleView view = WithholdingScheduleViews.toWithholdingScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingScheduleViews.toWithholdingScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
