package com.acme.finance.leasing.remeasurement.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        RemeasurementSummaryView view = RemeasurementSummaryViews.toRemeasurementSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementSummaryViews.toRemeasurementSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
