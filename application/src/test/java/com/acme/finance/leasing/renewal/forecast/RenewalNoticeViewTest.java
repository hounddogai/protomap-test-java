package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        RenewalNoticeView view = RenewalNoticeViews.toRenewalNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalNoticeViews.toRenewalNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
