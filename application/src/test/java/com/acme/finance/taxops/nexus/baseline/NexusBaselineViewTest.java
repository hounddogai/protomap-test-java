package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusBaseline item = NexusBaselines.newNexusBaseline("code-658", "title-901");
        NexusBaselineView view = NexusBaselineViews.toNexusBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusBaselineViews.toNexusBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
