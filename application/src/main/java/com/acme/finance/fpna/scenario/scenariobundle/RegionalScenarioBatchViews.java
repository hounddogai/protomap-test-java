package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalScenarioBatchViews {
    private RegionalScenarioBatchViews() {}

    public static RegionalScenarioBatchView toRegionalScenarioBatchView(RegionalScenarioBatch item) {
        return new RegionalScenarioBatchView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getChannel(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalScenarioBatchView> toRegionalScenarioBatchViews(List<RegionalScenarioBatch> items) {
        List<RegionalScenarioBatchView> views = new ArrayList<>();
        for (RegionalScenarioBatch item : items) {
            views.add(toRegionalScenarioBatchView(item));
        }
        return views;
    }

    public static double sumRegionalScenarioBatchView(RegionalScenarioBatchView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedGraceDays + (double) parsedCreatedAt + parsedThreshold;
    }
}
