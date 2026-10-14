package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        AmortizationTemplateView view = AmortizationTemplateViews.toAmortizationTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationTemplateViews.toAmortizationTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
