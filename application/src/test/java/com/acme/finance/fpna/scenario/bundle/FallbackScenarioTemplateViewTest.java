package com.acme.finance.fpna.scenario.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackScenarioTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("code-966", "title-180");
        FallbackScenarioTemplateView view = FallbackScenarioTemplateViews.toFallbackScenarioTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackScenarioTemplateViews.toFallbackScenarioTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
