package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateItem item = TemplateItems.newTemplateItem("code-765", "label-362");
        TemplateItemView view = TemplateItemViews.toTemplateItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateItemViews.toTemplateItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
