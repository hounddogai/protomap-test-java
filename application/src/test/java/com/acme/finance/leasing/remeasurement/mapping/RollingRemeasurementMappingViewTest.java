package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        RollingRemeasurementMappingView view = RollingRemeasurementMappingViews.toRollingRemeasurementMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingRemeasurementMappingViews.toRollingRemeasurementMappingViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
