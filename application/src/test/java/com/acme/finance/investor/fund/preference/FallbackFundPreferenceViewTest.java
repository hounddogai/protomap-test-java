package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackFundPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        FallbackFundPreferenceView view = FallbackFundPreferenceViews.toFallbackFundPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackFundPreferenceViews.toFallbackFundPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
