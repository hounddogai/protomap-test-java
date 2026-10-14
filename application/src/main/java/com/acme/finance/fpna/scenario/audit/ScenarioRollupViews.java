package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioRollupViews {
    private ScenarioRollupViews() {}

    public static ScenarioRollupView toScenarioRollupView(ScenarioRollup item) {
        return new ScenarioRollupView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioRollupView> toScenarioRollupViews(List<ScenarioRollup> items) {
        List<ScenarioRollupView> views = new ArrayList<>();
        for (ScenarioRollup item : items) {
            views.add(toScenarioRollupView(item));
        }
        return views;
    }

    public static double sumScenarioRollupView(ScenarioRollupView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedExposure + (double) parsedEndsAt;
    }
}
