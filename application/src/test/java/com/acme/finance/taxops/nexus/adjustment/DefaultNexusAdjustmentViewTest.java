package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        DefaultNexusAdjustmentView view = DefaultNexusAdjustmentViews.toDefaultNexusAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultNexusAdjustmentViews.toDefaultNexusAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
