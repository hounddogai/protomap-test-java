package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("code-296", "title-999");
        CappedScenarioMilestoneView view = CappedScenarioMilestoneViews.toCappedScenarioMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedScenarioMilestoneViews.toCappedScenarioMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
