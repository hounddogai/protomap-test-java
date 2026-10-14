package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("code-744", "title-912");
        TaxReturnPreferenceView view = TaxReturnPreferenceViews.toTaxReturnPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnPreferenceViews.toTaxReturnPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
