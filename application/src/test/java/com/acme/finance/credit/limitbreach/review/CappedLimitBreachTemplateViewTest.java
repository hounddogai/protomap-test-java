package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedLimitBreachTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("code-344", "label-904");
        CappedLimitBreachTemplateView view = CappedLimitBreachTemplateViews.toCappedLimitBreachTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedLimitBreachTemplateViews.toCappedLimitBreachTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
