package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("code-180", "title-843");
        RenewalTemplateView view = RenewalTemplateViews.toRenewalTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalTemplateViews.toRenewalTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
