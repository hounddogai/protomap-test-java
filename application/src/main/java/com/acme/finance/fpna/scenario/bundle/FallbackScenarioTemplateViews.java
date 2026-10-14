package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackScenarioTemplateViews {
    private FallbackScenarioTemplateViews() {}

    public static FallbackScenarioTemplateView toFallbackScenarioTemplateView(FallbackScenarioTemplate item) {
        return new FallbackScenarioTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getDescription(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getQuantity()),
                item.getPhone(),
                item.getEntityCode(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackScenarioTemplateView> toFallbackScenarioTemplateViews(List<FallbackScenarioTemplate> items) {
        List<FallbackScenarioTemplateView> views = new ArrayList<>();
        for (FallbackScenarioTemplate item : items) {
            views.add(toFallbackScenarioTemplateView(item));
        }
        return views;
    }

    public static double sumFallbackScenarioTemplateView(FallbackScenarioTemplateView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedValueDate + parsedCeiling + parsedRatio;
    }
}
