package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingPreference item = BillingPreferences.newBillingPreference("code-661", "label-157");
        BillingPreferenceView view = BillingPreferenceViews.toBillingPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingPreferenceViews.toBillingPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
