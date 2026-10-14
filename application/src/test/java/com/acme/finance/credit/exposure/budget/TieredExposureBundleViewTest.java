package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredExposureBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        TieredExposureBundleView view = TieredExposureBundleViews.toTieredExposureBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredExposureBundleViews.toTieredExposureBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
