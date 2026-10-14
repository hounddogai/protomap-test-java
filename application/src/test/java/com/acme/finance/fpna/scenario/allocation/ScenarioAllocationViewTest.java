package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        ScenarioAllocationView view = ScenarioAllocationViews.toScenarioAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioAllocationViews.toScenarioAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
