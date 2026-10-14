package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioOverrideViews {
    private ScenarioOverrideViews() {}

    public static ScenarioOverrideView toScenarioOverrideView(ScenarioOverride item) {
        return new ScenarioOverrideView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getRegion(), 80),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioOverrideView> toScenarioOverrideViews(List<ScenarioOverride> items) {
        List<ScenarioOverrideView> views = new ArrayList<>();
        for (ScenarioOverride item : items) {
            views.add(toScenarioOverrideView(item));
        }
        return views;
    }

    public static double sumScenarioOverrideView(ScenarioOverrideView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedTaxRate + parsedMaximum;
    }
}
