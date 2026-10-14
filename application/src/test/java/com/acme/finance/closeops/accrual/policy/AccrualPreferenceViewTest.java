package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualPreference item = AccrualPreferences.newAccrualPreference("code-602", "title-579");
        AccrualPreferenceView view = AccrualPreferenceViews.toAccrualPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualPreferenceViews.toAccrualPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
