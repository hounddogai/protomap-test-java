package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("code-352", "name-645");
        PurchaseCardExceptionView view = PurchaseCardExceptionViews.toPurchaseCardExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardExceptionViews.toPurchaseCardExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
