package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("code-528", "title-274");
        AllocationTemplateView view = AllocationTemplateViews.toAllocationTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationTemplateViews.toAllocationTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
