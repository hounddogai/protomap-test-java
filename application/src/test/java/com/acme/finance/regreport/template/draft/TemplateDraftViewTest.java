package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateDraft item = TemplateDrafts.newTemplateDraft("code-684", "title-544");
        TemplateDraftView view = TemplateDraftViews.toTemplateDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateDraftViews.toTemplateDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
