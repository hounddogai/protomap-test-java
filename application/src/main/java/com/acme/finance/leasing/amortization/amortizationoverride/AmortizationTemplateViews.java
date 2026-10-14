package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationTemplateViews {
    private AmortizationTemplateViews() {}

    public static AmortizationTemplateView toAmortizationTemplateView(AmortizationTemplate item) {
        return new AmortizationTemplateView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationTemplateView> toAmortizationTemplateViews(List<AmortizationTemplate> items) {
        List<AmortizationTemplateView> views = new ArrayList<>();
        for (AmortizationTemplate item : items) {
            views.add(toAmortizationTemplateView(item));
        }
        return views;
    }

    public static double sumAmortizationTemplateView(AmortizationTemplateView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedTaxRate;
    }
}
