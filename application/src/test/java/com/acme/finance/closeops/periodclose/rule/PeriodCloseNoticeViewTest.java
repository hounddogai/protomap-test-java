package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("code-313", "name-698");
        PeriodCloseNoticeView view = PeriodCloseNoticeViews.toPeriodCloseNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseNoticeViews.toPeriodCloseNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
