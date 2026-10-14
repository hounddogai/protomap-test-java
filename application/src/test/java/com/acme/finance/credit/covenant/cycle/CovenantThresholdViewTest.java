package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("code-114", "label-467");
        CovenantThresholdView view = CovenantThresholdViews.toCovenantThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantThresholdViews.toCovenantThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
