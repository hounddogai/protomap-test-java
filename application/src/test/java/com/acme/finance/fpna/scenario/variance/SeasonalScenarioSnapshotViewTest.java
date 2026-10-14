package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("code-171", "name-24");
        SeasonalScenarioSnapshotView view = SeasonalScenarioSnapshotViews.toSeasonalScenarioSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalScenarioSnapshotViews.toSeasonalScenarioSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
