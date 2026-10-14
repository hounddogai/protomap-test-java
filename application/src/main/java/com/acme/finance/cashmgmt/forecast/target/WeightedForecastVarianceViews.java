package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedForecastVarianceViews {
    private WeightedForecastVarianceViews() {}

    public static WeightedForecastVarianceView toWeightedForecastVarianceView(WeightedForecastVariance item) {
        return new WeightedForecastVarianceView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedForecastVarianceView> toWeightedForecastVarianceViews(List<WeightedForecastVariance> items) {
        List<WeightedForecastVarianceView> views = new ArrayList<>();
        for (WeightedForecastVariance item : items) {
            views.add(toWeightedForecastVarianceView(item));
        }
        return views;
    }

    public static double sumWeightedForecastVarianceView(WeightedForecastVarianceView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedScore + (double) parsedGraceDays + (double) parsedRevision;
    }
}
