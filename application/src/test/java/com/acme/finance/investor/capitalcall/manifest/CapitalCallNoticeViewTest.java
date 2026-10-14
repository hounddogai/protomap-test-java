package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        CapitalCallNoticeView view = CapitalCallNoticeViews.toCapitalCallNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallNoticeViews.toCapitalCallNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
