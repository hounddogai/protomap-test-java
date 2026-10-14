package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        LenientRemeasurementWindowView view = LenientRemeasurementWindowViews.toLenientRemeasurementWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientRemeasurementWindowViews.toLenientRemeasurementWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
