package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledScenarioTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledScenarioTemplate item = ScheduledScenarioTemplates.newScheduledScenarioTemplate("code-153", "name-877");
        ScheduledScenarioTemplateView view = ScheduledScenarioTemplateViews.toScheduledScenarioTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledScenarioTemplateViews.toScheduledScenarioTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
