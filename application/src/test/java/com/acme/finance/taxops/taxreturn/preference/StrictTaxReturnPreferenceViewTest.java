package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("code-869", "name-848");
        StrictTaxReturnPreferenceView view = StrictTaxReturnPreferenceViews.toStrictTaxReturnPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictTaxReturnPreferenceViews.toStrictTaxReturnPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
