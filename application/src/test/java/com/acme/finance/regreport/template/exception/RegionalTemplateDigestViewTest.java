package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalTemplateDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("code-741", "title-531");
        RegionalTemplateDigestView view = RegionalTemplateDigestViews.toRegionalTemplateDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalTemplateDigestViews.toRegionalTemplateDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
