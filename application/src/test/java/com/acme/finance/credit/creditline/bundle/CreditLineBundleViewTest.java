package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        CreditLineBundleView view = CreditLineBundleViews.toCreditLineBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineBundleViews.toCreditLineBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
