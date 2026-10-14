package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("code-4", "name-69");
        FilingAdjustmentView view = FilingAdjustmentViews.toFilingAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingAdjustmentViews.toFilingAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
