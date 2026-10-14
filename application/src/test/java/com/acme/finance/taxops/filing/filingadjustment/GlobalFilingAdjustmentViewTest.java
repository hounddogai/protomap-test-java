package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("code-925", "title-240");
        GlobalFilingAdjustmentView view = GlobalFilingAdjustmentViews.toGlobalFilingAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalFilingAdjustmentViews.toGlobalFilingAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
