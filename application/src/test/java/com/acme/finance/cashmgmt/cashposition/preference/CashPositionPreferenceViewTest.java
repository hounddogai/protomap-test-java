package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        CashPositionPreferenceView view = CashPositionPreferenceViews.toCashPositionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionPreferenceViews.toCashPositionPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
