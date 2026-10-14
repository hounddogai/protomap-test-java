package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackRemeasurementTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("code-671", "label-987");
        FallbackRemeasurementTemplateView view = FallbackRemeasurementTemplateViews.toFallbackRemeasurementTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackRemeasurementTemplateViews.toFallbackRemeasurementTemplateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
