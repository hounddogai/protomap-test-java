package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        RemeasurementRequestView view = RemeasurementRequestViews.toRemeasurementRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementRequestViews.toRemeasurementRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
