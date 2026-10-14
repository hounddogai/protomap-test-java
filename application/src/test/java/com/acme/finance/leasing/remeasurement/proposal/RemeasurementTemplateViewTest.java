package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("code-809", "title-453");
        RemeasurementTemplateView view = RemeasurementTemplateViews.toRemeasurementTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementTemplateViews.toRemeasurementTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
