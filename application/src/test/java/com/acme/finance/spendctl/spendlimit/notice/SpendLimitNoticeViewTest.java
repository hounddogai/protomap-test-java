package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("code-958", "name-895");
        SpendLimitNoticeView view = SpendLimitNoticeViews.toSpendLimitNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitNoticeViews.toSpendLimitNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
