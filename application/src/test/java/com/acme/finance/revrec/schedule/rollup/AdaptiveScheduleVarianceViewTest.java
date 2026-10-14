package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("code-859", "label-846");
        AdaptiveScheduleVarianceView view = AdaptiveScheduleVarianceViews.toAdaptiveScheduleVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveScheduleVarianceViews.toAdaptiveScheduleVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
