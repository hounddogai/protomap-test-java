package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusEstimate item = NexusEstimates.newNexusEstimate("code-950", "label-700");
        NexusEstimateView view = NexusEstimateViews.toNexusEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusEstimateViews.toNexusEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
