package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledAllocationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        ScheduledAllocationExceptionView view = ScheduledAllocationExceptionViews.toScheduledAllocationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledAllocationExceptionViews.toScheduledAllocationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
