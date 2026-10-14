package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioBaselineViews {
    private ScenarioBaselineViews() {}

    public static ScenarioBaselineView toScenarioBaselineView(ScenarioBaseline item) {
        return new ScenarioBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getCostCenter(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioBaselineView> toScenarioBaselineViews(List<ScenarioBaseline> items) {
        List<ScenarioBaselineView> views = new ArrayList<>();
        for (ScenarioBaseline item : items) {
            views.add(toScenarioBaselineView(item));
        }
        return views;
    }

    public static double sumScenarioBaselineView(ScenarioBaselineView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedDurationMinutes + parsedMargin + (double) parsedUpdatedAt;
    }
}
