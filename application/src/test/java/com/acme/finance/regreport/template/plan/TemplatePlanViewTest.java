package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplatePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        TemplatePlanView view = TemplatePlanViews.toTemplatePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplatePlanViews.toTemplatePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
