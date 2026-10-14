package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("code-516", "title-321");
        AdaptiveNexusSummaryView view = AdaptiveNexusSummaryViews.toAdaptiveNexusSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveNexusSummaryViews.toAdaptiveNexusSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
