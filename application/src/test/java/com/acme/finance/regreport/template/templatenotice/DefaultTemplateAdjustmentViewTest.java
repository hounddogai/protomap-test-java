package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("code-678", "name-941");
        DefaultTemplateAdjustmentView view = DefaultTemplateAdjustmentViews.toDefaultTemplateAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTemplateAdjustmentViews.toDefaultTemplateAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
