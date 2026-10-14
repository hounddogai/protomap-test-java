package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackExposureMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        FallbackExposureMappingView view = FallbackExposureMappingViews.toFallbackExposureMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackExposureMappingViews.toFallbackExposureMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
