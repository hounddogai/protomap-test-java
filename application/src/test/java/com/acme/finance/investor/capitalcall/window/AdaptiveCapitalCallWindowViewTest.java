package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        AdaptiveCapitalCallWindowView view = AdaptiveCapitalCallWindowViews.toAdaptiveCapitalCallWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCapitalCallWindowViews.toAdaptiveCapitalCallWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
