package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("code-841", "name-635");
        EliminationThresholdView view = EliminationThresholdViews.toEliminationThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationThresholdViews.toEliminationThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
