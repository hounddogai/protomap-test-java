package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictScheduleNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        StrictScheduleNoticeView view = StrictScheduleNoticeViews.toStrictScheduleNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictScheduleNoticeViews.toStrictScheduleNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
