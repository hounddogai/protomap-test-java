package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        ScenarioSnapshotView view = ScenarioSnapshotViews.toScenarioSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioSnapshotViews.toScenarioSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
