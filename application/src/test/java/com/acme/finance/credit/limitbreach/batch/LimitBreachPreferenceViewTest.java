package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("code-928", "name-342");
        LimitBreachPreferenceView view = LimitBreachPreferenceViews.toLimitBreachPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachPreferenceViews.toLimitBreachPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
