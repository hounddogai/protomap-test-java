package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        GlobalPlanVersionPreferenceView view = GlobalPlanVersionPreferenceViews.toGlobalPlanVersionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPlanVersionPreferenceViews.toGlobalPlanVersionPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
