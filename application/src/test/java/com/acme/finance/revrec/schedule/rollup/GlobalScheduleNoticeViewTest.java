package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("code-549", "title-549");
        GlobalScheduleNoticeView view = GlobalScheduleNoticeViews.toGlobalScheduleNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalScheduleNoticeViews.toGlobalScheduleNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
