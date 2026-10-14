package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioMetricViews {
    private ScenarioMetricViews() {}

    public static ScenarioMetricView toScenarioMetricView(ScenarioMetric item) {
        return new ScenarioMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getOwnerId(),
                String.valueOf(item.isActive()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioMetricView> toScenarioMetricViews(List<ScenarioMetric> items) {
        List<ScenarioMetricView> views = new ArrayList<>();
        for (ScenarioMetric item : items) {
            views.add(toScenarioMetricView(item));
        }
        return views;
    }

    public static double sumScenarioMetricView(ScenarioMetricView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCapacity;
    }
}
