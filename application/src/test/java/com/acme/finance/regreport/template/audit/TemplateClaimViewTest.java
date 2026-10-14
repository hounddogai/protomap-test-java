package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateClaim item = TemplateClaims.newTemplateClaim("code-623", "title-439");
        TemplateClaimView view = TemplateClaimViews.toTemplateClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateClaimViews.toTemplateClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
