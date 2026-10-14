package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultScenarioWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        DefaultScenarioWindowView view = DefaultScenarioWindowViews.toDefaultScenarioWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultScenarioWindowViews.toDefaultScenarioWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
