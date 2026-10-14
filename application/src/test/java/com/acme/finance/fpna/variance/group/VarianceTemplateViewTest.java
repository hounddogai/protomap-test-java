package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("code-827", "title-445");
        VarianceTemplateView view = VarianceTemplateViews.toVarianceTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceTemplateViews.toVarianceTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
