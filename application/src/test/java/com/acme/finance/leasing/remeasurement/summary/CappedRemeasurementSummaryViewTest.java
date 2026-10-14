package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        CappedRemeasurementSummaryView view = CappedRemeasurementSummaryViews.toCappedRemeasurementSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedRemeasurementSummaryViews.toCappedRemeasurementSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
