package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingRollup item = BillingRollups.newBillingRollup("code-6", "name-907");
        BillingRollupView view = BillingRollupViews.toBillingRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingRollupViews.toBillingRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
