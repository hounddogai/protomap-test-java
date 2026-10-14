package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("code-815", "title-976");
        StatutoryReturnTemplateView view = StatutoryReturnTemplateViews.toStatutoryReturnTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnTemplateViews.toStatutoryReturnTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
