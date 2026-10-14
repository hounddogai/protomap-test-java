package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("code-387", "name-418");
        ScenarioRecordView view = ScenarioRecordViews.toScenarioRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioRecordViews.toScenarioRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
