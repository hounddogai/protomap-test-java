package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalNexusRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("code-71", "title-417");
        SeasonalNexusRequestView view = SeasonalNexusRequestViews.toSeasonalNexusRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalNexusRequestViews.toSeasonalNexusRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
