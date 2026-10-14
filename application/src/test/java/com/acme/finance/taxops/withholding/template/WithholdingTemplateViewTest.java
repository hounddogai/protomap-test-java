package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("code-191", "name-966");
        WithholdingTemplateView view = WithholdingTemplateViews.toWithholdingTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingTemplateViews.toWithholdingTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
