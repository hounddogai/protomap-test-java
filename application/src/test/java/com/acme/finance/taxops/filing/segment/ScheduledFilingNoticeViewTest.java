package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("code-824", "label-857");
        ScheduledFilingNoticeView view = ScheduledFilingNoticeViews.toScheduledFilingNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledFilingNoticeViews.toScheduledFilingNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
