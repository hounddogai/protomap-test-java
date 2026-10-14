package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        RemeasurementOverrideView view = RemeasurementOverrideViews.toRemeasurementOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementOverrideViews.toRemeasurementOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
