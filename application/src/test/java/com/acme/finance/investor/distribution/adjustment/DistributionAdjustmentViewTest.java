package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("code-22", "label-29");
        DistributionAdjustmentView view = DistributionAdjustmentViews.toDistributionAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionAdjustmentViews.toDistributionAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
