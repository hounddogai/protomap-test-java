package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        PrimaryAllocationExceptionView view = PrimaryAllocationExceptionViews.toPrimaryAllocationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryAllocationExceptionViews.toPrimaryAllocationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
