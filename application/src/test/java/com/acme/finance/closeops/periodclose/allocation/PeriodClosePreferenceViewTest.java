package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodClosePreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("code-333", "label-699");
        PeriodClosePreferenceView view = PeriodClosePreferenceViews.toPeriodClosePreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodClosePreferenceViews.toPeriodClosePreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
