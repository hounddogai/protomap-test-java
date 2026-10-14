package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplatePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        TemplatePolicyView view = TemplatePolicyViews.toTemplatePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplatePolicyViews.toTemplatePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
