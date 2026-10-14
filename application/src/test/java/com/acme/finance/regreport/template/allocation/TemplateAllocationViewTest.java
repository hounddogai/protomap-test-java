package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        TemplateAllocationView view = TemplateAllocationViews.toTemplateAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateAllocationViews.toTemplateAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
