package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingThreshold item = FilingThresholds.newFilingThreshold("code-620", "name-753");
        FilingThresholdView view = FilingThresholdViews.toFilingThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingThresholdViews.toFilingThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
