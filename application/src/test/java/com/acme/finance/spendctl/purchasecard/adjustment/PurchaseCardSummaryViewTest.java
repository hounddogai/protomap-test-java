package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardSummary item = PurchaseCardSummaries.newPurchaseCardSummary("code-754", "name-238");
        PurchaseCardSummaryView view = PurchaseCardSummaryViews.toPurchaseCardSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardSummaryViews.toPurchaseCardSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
