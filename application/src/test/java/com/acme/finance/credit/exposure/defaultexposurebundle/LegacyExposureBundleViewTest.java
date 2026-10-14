package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyExposureBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("code-331", "name-783");
        LegacyExposureBundleView view = LegacyExposureBundleViews.toLegacyExposureBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyExposureBundleViews.toLegacyExposureBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
