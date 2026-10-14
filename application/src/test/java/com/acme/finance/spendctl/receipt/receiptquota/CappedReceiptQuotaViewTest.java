package com.acme.finance.spendctl.receipt.receiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedReceiptQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("code-342", "name-758");
        CappedReceiptQuotaView view = CappedReceiptQuotaViews.toCappedReceiptQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedReceiptQuotaViews.toCappedReceiptQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
