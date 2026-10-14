package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("code-32", "name-284");
        DeferralTemplateView view = DeferralTemplateViews.toDeferralTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralTemplateViews.toDeferralTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
