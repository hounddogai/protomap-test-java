package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        ExposureRollupView view = ExposureRollupViews.toExposureRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureRollupViews.toExposureRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
