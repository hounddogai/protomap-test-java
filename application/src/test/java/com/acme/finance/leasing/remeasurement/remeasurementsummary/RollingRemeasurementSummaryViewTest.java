package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        RollingRemeasurementSummaryView view = RollingRemeasurementSummaryViews.toRollingRemeasurementSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingRemeasurementSummaryViews.toRollingRemeasurementSummaryViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
