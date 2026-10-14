package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        AccrualNoticeView view = AccrualNoticeViews.toAccrualNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualNoticeViews.toAccrualNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
