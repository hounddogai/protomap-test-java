package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioThresholdViews {
    private ScenarioThresholdViews() {}

    public static ScenarioThresholdView toScenarioThresholdView(ScenarioThreshold item) {
        return new ScenarioThresholdView(
                item.getCode(),
                item.getName(),
                item.getExternalRef(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioThresholdView> toScenarioThresholdViews(List<ScenarioThreshold> items) {
        List<ScenarioThresholdView> views = new ArrayList<>();
        for (ScenarioThreshold item : items) {
            views.add(toScenarioThresholdView(item));
        }
        return views;
    }

    public static double sumScenarioThresholdView(ScenarioThresholdView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedSequence + parsedWeight;
    }
}
