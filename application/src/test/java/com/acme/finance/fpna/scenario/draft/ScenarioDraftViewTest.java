package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        ScenarioDraftView view = ScenarioDraftViews.toScenarioDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioDraftViews.toScenarioDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
