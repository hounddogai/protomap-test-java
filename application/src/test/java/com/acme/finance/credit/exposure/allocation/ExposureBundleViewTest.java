package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        ExposureBundleView view = ExposureBundleViews.toExposureBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureBundleViews.toExposureBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
