package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingTemplateOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("code-931", "title-403");
        PendingTemplateOverrideView view = PendingTemplateOverrideViews.toPendingTemplateOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingTemplateOverrideViews.toPendingTemplateOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
