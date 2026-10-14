package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackWithholdingExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackWithholdingException item = FallbackWithholdingExceptions.newFallbackWithholdingException("code-961", "name-3");
        FallbackWithholdingExceptionView view = FallbackWithholdingExceptionViews.toFallbackWithholdingExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackWithholdingExceptionViews.toFallbackWithholdingExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
