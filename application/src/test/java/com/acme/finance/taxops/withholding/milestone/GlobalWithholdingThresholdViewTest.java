package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("code-992", "name-810");
        GlobalWithholdingThresholdView view = GlobalWithholdingThresholdViews.toGlobalWithholdingThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalWithholdingThresholdViews.toGlobalWithholdingThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
