package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        TemplateAdjustmentView view = TemplateAdjustmentViews.toTemplateAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateAdjustmentViews.toTemplateAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
