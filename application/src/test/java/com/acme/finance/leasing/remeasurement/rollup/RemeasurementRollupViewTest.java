package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        RemeasurementRollupView view = RemeasurementRollupViews.toRemeasurementRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementRollupViews.toRemeasurementRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
