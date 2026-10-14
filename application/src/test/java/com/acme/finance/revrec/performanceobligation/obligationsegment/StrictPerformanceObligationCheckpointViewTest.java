package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("code-671", "title-146");
        StrictPerformanceObligationCheckpointView view = StrictPerformanceObligationCheckpointViews.toStrictPerformanceObligationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPerformanceObligationCheckpointViews.toStrictPerformanceObligationCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
