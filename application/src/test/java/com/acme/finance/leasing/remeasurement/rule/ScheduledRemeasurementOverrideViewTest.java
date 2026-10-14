package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledRemeasurementOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        ScheduledRemeasurementOverrideView view = ScheduledRemeasurementOverrideViews.toScheduledRemeasurementOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledRemeasurementOverrideViews.toScheduledRemeasurementOverrideViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
