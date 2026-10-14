package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        TemplateRequestView view = TemplateRequestViews.toTemplateRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateRequestViews.toTemplateRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
