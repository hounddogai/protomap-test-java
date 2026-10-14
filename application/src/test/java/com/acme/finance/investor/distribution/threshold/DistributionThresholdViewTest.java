package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("code-790", "title-76");
        DistributionThresholdView view = DistributionThresholdViews.toDistributionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionThresholdViews.toDistributionThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
