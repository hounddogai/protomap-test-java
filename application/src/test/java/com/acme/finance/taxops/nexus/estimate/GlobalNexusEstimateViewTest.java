package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalNexusEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("code-694", "title-93");
        GlobalNexusEstimateView view = GlobalNexusEstimateViews.toGlobalNexusEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalNexusEstimateViews.toGlobalNexusEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
