package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        LenientRemeasurementRollupView view = LenientRemeasurementRollupViews.toLenientRemeasurementRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientRemeasurementRollupViews.toLenientRemeasurementRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
