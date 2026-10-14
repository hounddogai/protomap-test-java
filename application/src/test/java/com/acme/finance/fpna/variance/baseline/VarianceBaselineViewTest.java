package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("code-309", "label-942");
        VarianceBaselineView view = VarianceBaselineViews.toVarianceBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceBaselineViews.toVarianceBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
