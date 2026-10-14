package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledExposureBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        ScheduledExposureBundleView view = ScheduledExposureBundleViews.toScheduledExposureBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledExposureBundleViews.toScheduledExposureBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
