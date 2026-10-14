package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        VarianceAdjustmentView view = VarianceAdjustmentViews.toVarianceAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceAdjustmentViews.toVarianceAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
