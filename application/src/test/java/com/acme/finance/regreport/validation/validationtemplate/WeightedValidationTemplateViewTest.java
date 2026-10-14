package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedValidationTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        WeightedValidationTemplateView view = WeightedValidationTemplateViews.toWeightedValidationTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedValidationTemplateViews.toWeightedValidationTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
