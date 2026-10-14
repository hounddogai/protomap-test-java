package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        TemplateEntryView view = TemplateEntryViews.toTemplateEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateEntryViews.toTemplateEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
