package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyExposureVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyExposureVariance item = LegacyExposureVariances.newLegacyExposureVariance("code-83", "name-640");
        LegacyExposureVarianceView view = LegacyExposureVarianceViews.toLegacyExposureVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyExposureVarianceViews.toLegacyExposureVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
