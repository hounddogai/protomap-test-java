package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredNexusEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        TieredNexusEstimateView view = TieredNexusEstimateViews.toTieredNexusEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredNexusEstimateViews.toTieredNexusEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
