package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        LenientLimitBreachPreferenceView view = LenientLimitBreachPreferenceViews.toLenientLimitBreachPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientLimitBreachPreferenceViews.toLenientLimitBreachPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
