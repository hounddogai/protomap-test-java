package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("code-879", "name-273");
        ReceiptNoticeView view = ReceiptNoticeViews.toReceiptNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptNoticeViews.toReceiptNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
