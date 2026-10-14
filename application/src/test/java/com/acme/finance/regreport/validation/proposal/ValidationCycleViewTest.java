package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationCycle item = ValidationCycles.newValidationCycle("code-196", "name-857");
        ValidationCycleView view = ValidationCycleViews.toValidationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationCycleViews.toValidationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
