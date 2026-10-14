package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        DefaultPurchaseCardPreferenceView view = DefaultPurchaseCardPreferenceViews.toDefaultPurchaseCardPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultPurchaseCardPreferenceViews.toDefaultPurchaseCardPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
