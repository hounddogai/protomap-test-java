package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackNavTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        FallbackNavTemplateView view = FallbackNavTemplateViews.toFallbackNavTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackNavTemplateViews.toFallbackNavTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
