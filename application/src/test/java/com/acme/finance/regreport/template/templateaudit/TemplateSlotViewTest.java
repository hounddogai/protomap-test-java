package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateSlot item = TemplateSlots.newTemplateSlot("code-509", "title-562");
        TemplateSlotView view = TemplateSlotViews.toTemplateSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateSlotViews.toTemplateSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
