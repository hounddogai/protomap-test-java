package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultNavPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("code-927", "label-703");
        DefaultNavPreferenceView view = DefaultNavPreferenceViews.toDefaultNavPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultNavPreferenceViews.toDefaultNavPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
