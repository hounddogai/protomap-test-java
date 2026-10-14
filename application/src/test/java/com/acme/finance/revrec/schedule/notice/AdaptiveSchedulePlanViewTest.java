package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        AdaptiveSchedulePlanView view = AdaptiveSchedulePlanViews.toAdaptiveSchedulePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveSchedulePlanViews.toAdaptiveSchedulePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
