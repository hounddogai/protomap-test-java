package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        PrimaryVarianceThresholdView view = PrimaryVarianceThresholdViews.toPrimaryVarianceThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryVarianceThresholdViews.toPrimaryVarianceThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
