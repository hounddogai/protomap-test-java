package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictVarianceThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        StrictVarianceThresholdView view = StrictVarianceThresholdViews.toStrictVarianceThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictVarianceThresholdViews.toStrictVarianceThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
