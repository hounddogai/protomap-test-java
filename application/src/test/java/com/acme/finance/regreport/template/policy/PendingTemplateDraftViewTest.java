package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingTemplateDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        PendingTemplateDraftView view = PendingTemplateDraftViews.toPendingTemplateDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingTemplateDraftViews.toPendingTemplateDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
