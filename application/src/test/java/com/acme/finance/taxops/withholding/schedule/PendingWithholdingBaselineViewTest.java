package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingWithholdingBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("code-877", "title-464");
        PendingWithholdingBaselineView view = PendingWithholdingBaselineViews.toPendingWithholdingBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingWithholdingBaselineViews.toPendingWithholdingBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
