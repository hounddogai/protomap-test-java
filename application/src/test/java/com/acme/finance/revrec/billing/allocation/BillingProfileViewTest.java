package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        BillingProfileView view = BillingProfileViews.toBillingProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingProfileViews.toBillingProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
