package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackRemeasurementTemplateViews {
    private FallbackRemeasurementTemplateViews() {}

    public static FallbackRemeasurementTemplateView toFallbackRemeasurementTemplateView(FallbackRemeasurementTemplate item) {
        return new FallbackRemeasurementTemplateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getFiscalPeriod(), 120),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackRemeasurementTemplateView> toFallbackRemeasurementTemplateViews(List<FallbackRemeasurementTemplate> items) {
        List<FallbackRemeasurementTemplateView> views = new ArrayList<>();
        for (FallbackRemeasurementTemplate item : items) {
            views.add(toFallbackRemeasurementTemplateView(item));
        }
        return views;
    }

    public static double sumFallbackRemeasurementTemplateView(FallbackRemeasurementTemplateView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedAmount;
    }
}
