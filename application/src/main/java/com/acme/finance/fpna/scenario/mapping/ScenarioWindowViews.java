package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioWindowViews {
    private ScenarioWindowViews() {}

    public static ScenarioWindowView toScenarioWindowView(ScenarioWindow item) {
        return new ScenarioWindowView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getNotes(), 64),
                item.getLabel(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioWindowView> toScenarioWindowViews(List<ScenarioWindow> items) {
        List<ScenarioWindowView> views = new ArrayList<>();
        for (ScenarioWindow item : items) {
            views.add(toScenarioWindowView(item));
        }
        return views;
    }

    public static double sumScenarioWindowView(ScenarioWindowView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedWeight;
    }
}
