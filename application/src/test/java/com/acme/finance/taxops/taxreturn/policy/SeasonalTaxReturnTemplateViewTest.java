package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("code-659", "title-565");
        SeasonalTaxReturnTemplateView view = SeasonalTaxReturnTemplateViews.toSeasonalTaxReturnTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalTaxReturnTemplateViews.toSeasonalTaxReturnTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
