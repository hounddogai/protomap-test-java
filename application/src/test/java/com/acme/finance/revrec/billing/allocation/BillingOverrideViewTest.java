package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingOverride item = BillingOverrides.newBillingOverride("code-809", "name-288");
        BillingOverrideView view = BillingOverrideViews.toBillingOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingOverrideViews.toBillingOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
