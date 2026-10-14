package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("code-913", "label-965");
        LegacyAccrualPreferenceView view = LegacyAccrualPreferenceViews.toLegacyAccrualPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAccrualPreferenceViews.toLegacyAccrualPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
