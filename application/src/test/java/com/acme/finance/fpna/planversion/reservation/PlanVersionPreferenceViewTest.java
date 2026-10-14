package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("code-490", "name-993");
        PlanVersionPreferenceView view = PlanVersionPreferenceViews.toPlanVersionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionPreferenceViews.toPlanVersionPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
