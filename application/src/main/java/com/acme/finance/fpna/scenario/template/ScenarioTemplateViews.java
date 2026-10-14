package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioTemplateViews {
    private ScenarioTemplateViews() {}

    public static ScenarioTemplateView toScenarioTemplateView(ScenarioTemplate item) {
        return new ScenarioTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getCategory(), 120),
                Text.truncate(item.getInvoiceRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getNotes(),
                item.getOwnerId(),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioTemplateView> toScenarioTemplateViews(List<ScenarioTemplate> items) {
        List<ScenarioTemplateView> views = new ArrayList<>();
        for (ScenarioTemplate item : items) {
            views.add(toScenarioTemplateView(item));
        }
        return views;
    }

    public static double sumScenarioTemplateView(ScenarioTemplateView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedThreshold;
    }
}
