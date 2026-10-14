package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("code-628", "title-974");
        RemeasurementMappingView view = RemeasurementMappingViews.toRemeasurementMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementMappingViews.toRemeasurementMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
