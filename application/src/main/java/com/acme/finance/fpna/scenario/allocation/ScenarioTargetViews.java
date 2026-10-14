package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioTargetViews {
    private ScenarioTargetViews() {}

    public static ScenarioTargetView toScenarioTargetView(ScenarioTarget item) {
        return new ScenarioTargetView(
                item.getCode(),
                item.getLabel(),
                item.getLedgerCode(),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioTargetView> toScenarioTargetViews(List<ScenarioTarget> items) {
        List<ScenarioTargetView> views = new ArrayList<>();
        for (ScenarioTarget item : items) {
            views.add(toScenarioTargetView(item));
        }
        return views;
    }

    public static double sumScenarioTargetView(ScenarioTargetView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCreatedAt + parsedRatio + (double) parsedCapacity;
    }
}
