package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationBatch item = ValidationBatches.newValidationBatch("code-540", "label-80");
        ValidationBatchView view = ValidationBatchViews.toValidationBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationBatchViews.toValidationBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
