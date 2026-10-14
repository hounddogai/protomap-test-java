package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateWindow item = TemplateWindows.newTemplateWindow("code-543", "label-889");
        TemplateWindowView view = TemplateWindowViews.toTemplateWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateWindowViews.toTemplateWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
