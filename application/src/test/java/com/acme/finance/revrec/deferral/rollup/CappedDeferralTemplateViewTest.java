package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedDeferralTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        CappedDeferralTemplateView view = CappedDeferralTemplateViews.toCappedDeferralTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedDeferralTemplateViews.toCappedDeferralTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
