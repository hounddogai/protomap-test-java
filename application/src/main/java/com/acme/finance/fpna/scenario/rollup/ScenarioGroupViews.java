package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioGroupViews {
    private ScenarioGroupViews() {}

    public static ScenarioGroupView toScenarioGroupView(ScenarioGroup item) {
        return new ScenarioGroupView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLedgerCode(),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioGroupView> toScenarioGroupViews(List<ScenarioGroup> items) {
        List<ScenarioGroupView> views = new ArrayList<>();
        for (ScenarioGroup item : items) {
            views.add(toScenarioGroupView(item));
        }
        return views;
    }

    public static double sumScenarioGroupView(ScenarioGroupView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedThreshold;
    }
}
