package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePricePreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        StandalonePricePreferenceView view = StandalonePricePreferenceViews.toStandalonePricePreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePricePreferenceViews.toStandalonePricePreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
