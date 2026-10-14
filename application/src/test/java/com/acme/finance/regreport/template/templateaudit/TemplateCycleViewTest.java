package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateCycle item = TemplateCycles.newTemplateCycle("code-759", "title-607");
        TemplateCycleView view = TemplateCycleViews.toTemplateCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateCycleViews.toTemplateCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
