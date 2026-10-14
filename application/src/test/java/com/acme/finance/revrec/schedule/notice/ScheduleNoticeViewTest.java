package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleNotice item = ScheduleNotices.newScheduleNotice("code-154", "name-263");
        ScheduleNoticeView view = ScheduleNoticeViews.toScheduleNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleNoticeViews.toScheduleNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
