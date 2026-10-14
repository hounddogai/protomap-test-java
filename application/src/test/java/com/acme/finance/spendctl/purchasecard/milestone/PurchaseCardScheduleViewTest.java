package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("code-303", "title-17");
        PurchaseCardScheduleView view = PurchaseCardScheduleViews.toPurchaseCardScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardScheduleViews.toPurchaseCardScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
