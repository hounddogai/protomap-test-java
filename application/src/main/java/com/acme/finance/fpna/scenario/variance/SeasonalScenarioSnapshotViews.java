package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalScenarioSnapshotViews {
    private SeasonalScenarioSnapshotViews() {}

    public static SeasonalScenarioSnapshotView toSeasonalScenarioSnapshotView(SeasonalScenarioSnapshot item) {
        return new SeasonalScenarioSnapshotView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBatchSize()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalScenarioSnapshotView> toSeasonalScenarioSnapshotViews(List<SeasonalScenarioSnapshot> items) {
        List<SeasonalScenarioSnapshotView> views = new ArrayList<>();
        for (SeasonalScenarioSnapshot item : items) {
            views.add(toSeasonalScenarioSnapshotView(item));
        }
        return views;
    }

    public static double sumSeasonalScenarioSnapshotView(SeasonalScenarioSnapshotView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedWindowDays + parsedCost + (double) parsedBatchSize;
    }
}
