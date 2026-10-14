package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateMapping item = TemplateMappings.newTemplateMapping("code-104", "name-747");
        TemplateMappingView view = TemplateMappingViews.toTemplateMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateMappingViews.toTemplateMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
