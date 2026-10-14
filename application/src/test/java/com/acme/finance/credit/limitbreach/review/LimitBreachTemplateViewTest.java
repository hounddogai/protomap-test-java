package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("code-704", "label-567");
        LimitBreachTemplateView view = LimitBreachTemplateViews.toLimitBreachTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachTemplateViews.toLimitBreachTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
