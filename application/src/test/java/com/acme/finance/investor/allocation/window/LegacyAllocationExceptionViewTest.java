package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAllocationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        LegacyAllocationExceptionView view = LegacyAllocationExceptionViews.toLegacyAllocationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAllocationExceptionViews.toLegacyAllocationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
