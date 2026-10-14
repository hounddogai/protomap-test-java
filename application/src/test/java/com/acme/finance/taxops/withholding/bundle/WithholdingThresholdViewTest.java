package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        WithholdingThresholdView view = WithholdingThresholdViews.toWithholdingThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingThresholdViews.toWithholdingThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
