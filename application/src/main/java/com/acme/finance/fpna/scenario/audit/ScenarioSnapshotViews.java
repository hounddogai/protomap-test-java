package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioSnapshotViews {
    private ScenarioSnapshotViews() {}

    public static ScenarioSnapshotView toScenarioSnapshotView(ScenarioSnapshot item) {
        return new ScenarioSnapshotView(
                item.getCode(),
                item.getLabel(),
                item.getCurrency(),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getUnit(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioSnapshotView> toScenarioSnapshotViews(List<ScenarioSnapshot> items) {
        List<ScenarioSnapshotView> views = new ArrayList<>();
        for (ScenarioSnapshot item : items) {
            views.add(toScenarioSnapshotView(item));
        }
        return views;
    }

    public static double sumScenarioSnapshotView(ScenarioSnapshotView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedRatio + (double) parsedWindowDays + parsedFloorValue;
    }
}
