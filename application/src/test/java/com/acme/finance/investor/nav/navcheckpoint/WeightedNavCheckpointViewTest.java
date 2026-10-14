package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedNavCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        WeightedNavCheckpointView view = WeightedNavCheckpointViews.toWeightedNavCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedNavCheckpointViews.toWeightedNavCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
