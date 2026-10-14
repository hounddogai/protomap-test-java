package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("code-159", "name-421");
        LenientValidationAdjustmentView view = LenientValidationAdjustmentViews.toLenientValidationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientValidationAdjustmentViews.toLenientValidationAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
