package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        FundNoticeView view = FundNoticeViews.toFundNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundNoticeViews.toFundNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
