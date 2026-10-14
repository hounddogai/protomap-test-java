package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioSummaryViews {
    private ScenarioSummaryViews() {}

    public static ScenarioSummaryView toScenarioSummaryView(ScenarioSummary item) {
        return new ScenarioSummaryView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioSummaryView> toScenarioSummaryViews(List<ScenarioSummary> items) {
        List<ScenarioSummaryView> views = new ArrayList<>();
        for (ScenarioSummary item : items) {
            views.add(toScenarioSummaryView(item));
        }
        return views;
    }

    public static double sumScenarioSummaryView(ScenarioSummaryView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedExposure + parsedAmount + (double) parsedLimit;
    }
}
