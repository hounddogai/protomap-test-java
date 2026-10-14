package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        ForecastDigestView view = ForecastDigestViews.toForecastDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastDigestViews.toForecastDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
