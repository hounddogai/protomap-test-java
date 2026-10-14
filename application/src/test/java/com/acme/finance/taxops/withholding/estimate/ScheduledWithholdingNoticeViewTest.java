package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("code-399", "name-746");
        ScheduledWithholdingNoticeView view = ScheduledWithholdingNoticeViews.toScheduledWithholdingNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledWithholdingNoticeViews.toScheduledWithholdingNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
