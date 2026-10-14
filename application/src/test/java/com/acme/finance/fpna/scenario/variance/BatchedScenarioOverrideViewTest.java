package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        BatchedScenarioOverrideView view = BatchedScenarioOverrideViews.toBatchedScenarioOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedScenarioOverrideViews.toBatchedScenarioOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
