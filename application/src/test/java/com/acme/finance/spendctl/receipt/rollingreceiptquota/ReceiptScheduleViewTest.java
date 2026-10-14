package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("code-917", "name-441");
        ReceiptScheduleView view = ReceiptScheduleViews.toReceiptScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptScheduleViews.toReceiptScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
