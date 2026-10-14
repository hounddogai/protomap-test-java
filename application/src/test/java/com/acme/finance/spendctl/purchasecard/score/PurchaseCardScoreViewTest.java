package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("code-713", "title-791");
        PurchaseCardScoreView view = PurchaseCardScoreViews.toPurchaseCardScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardScoreViews.toPurchaseCardScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
