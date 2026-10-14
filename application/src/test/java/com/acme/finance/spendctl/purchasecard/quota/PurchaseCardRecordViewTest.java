package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        PurchaseCardRecordView view = PurchaseCardRecordViews.toPurchaseCardRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardRecordViews.toPurchaseCardRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
