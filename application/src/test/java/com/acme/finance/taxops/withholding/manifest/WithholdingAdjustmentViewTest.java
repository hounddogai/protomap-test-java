package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("code-748", "label-663");
        WithholdingAdjustmentView view = WithholdingAdjustmentViews.toWithholdingAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingAdjustmentViews.toWithholdingAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
