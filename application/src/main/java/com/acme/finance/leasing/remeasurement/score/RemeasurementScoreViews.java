package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementScoreViews {
    private RemeasurementScoreViews() {}

    public static RemeasurementScoreView toRemeasurementScoreView(RemeasurementScore item) {
        return new RemeasurementScoreView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isActive()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementScoreView> toRemeasurementScoreViews(List<RemeasurementScore> items) {
        List<RemeasurementScoreView> views = new ArrayList<>();
        for (RemeasurementScore item : items) {
            views.add(toRemeasurementScoreView(item));
        }
        return views;
    }

    public static double sumRemeasurementScoreView(RemeasurementScoreView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedVersion + parsedCost + parsedScore;
    }
}
