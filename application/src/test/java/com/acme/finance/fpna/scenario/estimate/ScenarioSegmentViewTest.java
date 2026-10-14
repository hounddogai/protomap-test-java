package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioSegment item = ScenarioSegments.newScenarioSegment("code-548", "label-366");
        ScenarioSegmentView view = ScenarioSegmentViews.toScenarioSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioSegmentViews.toScenarioSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
