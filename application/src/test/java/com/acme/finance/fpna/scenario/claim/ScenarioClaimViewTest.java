package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        ScenarioClaimView view = ScenarioClaimViews.toScenarioClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioClaimViews.toScenarioClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
