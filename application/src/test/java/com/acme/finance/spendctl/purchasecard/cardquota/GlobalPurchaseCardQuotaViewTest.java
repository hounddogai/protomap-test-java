package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("code-717", "name-384");
        GlobalPurchaseCardQuotaView view = GlobalPurchaseCardQuotaViews.toGlobalPurchaseCardQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPurchaseCardQuotaViews.toGlobalPurchaseCardQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
