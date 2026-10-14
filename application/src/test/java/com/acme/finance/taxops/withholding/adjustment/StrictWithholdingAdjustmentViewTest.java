package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictWithholdingAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictWithholdingAdjustment item = StrictWithholdingAdjustments.newStrictWithholdingAdjustment("code-187", "label-84");
        StrictWithholdingAdjustmentView view = StrictWithholdingAdjustmentViews.toStrictWithholdingAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictWithholdingAdjustmentViews.toStrictWithholdingAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
