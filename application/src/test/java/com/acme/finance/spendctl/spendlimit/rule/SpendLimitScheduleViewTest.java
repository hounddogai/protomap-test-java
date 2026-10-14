package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        SpendLimitScheduleView view = SpendLimitScheduleViews.toSpendLimitScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitScheduleViews.toSpendLimitScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
