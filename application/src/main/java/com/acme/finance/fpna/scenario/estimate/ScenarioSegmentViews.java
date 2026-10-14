package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioSegmentViews {
    private ScenarioSegmentViews() {}

    public static ScenarioSegmentView toScenarioSegmentView(ScenarioSegment item) {
        return new ScenarioSegmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getGlAccount(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioSegmentView> toScenarioSegmentViews(List<ScenarioSegment> items) {
        List<ScenarioSegmentView> views = new ArrayList<>();
        for (ScenarioSegment item : items) {
            views.add(toScenarioSegmentView(item));
        }
        return views;
    }

    public static double sumScenarioSegmentView(ScenarioSegmentView view) {
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRate;
    }
}
