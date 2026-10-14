package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedForecastSegmentViews {
    private WeightedForecastSegmentViews() {}

    public static WeightedForecastSegmentView toWeightedForecastSegmentView(WeightedForecastSegment item) {
        return new WeightedForecastSegmentView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedForecastSegmentView> toWeightedForecastSegmentViews(List<WeightedForecastSegment> items) {
        List<WeightedForecastSegmentView> views = new ArrayList<>();
        for (WeightedForecastSegment item : items) {
            views.add(toWeightedForecastSegmentView(item));
        }
        return views;
    }

    public static double sumWeightedForecastSegmentView(WeightedForecastSegmentView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedCeiling + (double) parsedSequence;
    }
}
