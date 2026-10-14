package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCapitalCallTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("code-630", "name-14");
        SeasonalCapitalCallTemplateView view = SeasonalCapitalCallTemplateViews.toSeasonalCapitalCallTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCapitalCallTemplateViews.toSeasonalCapitalCallTemplateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
