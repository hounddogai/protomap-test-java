package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        TemplateDigestView view = TemplateDigestViews.toTemplateDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateDigestViews.toTemplateDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
