package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        AdaptiveDriverBaselineView view = AdaptiveDriverBaselineViews.toAdaptiveDriverBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveDriverBaselineViews.toAdaptiveDriverBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
