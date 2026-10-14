package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        SpendLimitPreferenceView view = SpendLimitPreferenceViews.toSpendLimitPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitPreferenceViews.toSpendLimitPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
