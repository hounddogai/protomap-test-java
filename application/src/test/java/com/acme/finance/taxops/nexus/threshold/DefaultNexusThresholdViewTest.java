package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultNexusThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("code-591", "label-764");
        DefaultNexusThresholdView view = DefaultNexusThresholdViews.toDefaultNexusThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultNexusThresholdViews.toDefaultNexusThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
