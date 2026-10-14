package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralNotice item = DeferralNotices.newDeferralNotice("code-91", "label-533");
        DeferralNoticeView view = DeferralNoticeViews.toDeferralNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralNoticeViews.toDeferralNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
