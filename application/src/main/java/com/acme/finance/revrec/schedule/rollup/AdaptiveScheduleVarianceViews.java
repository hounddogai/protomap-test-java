package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveScheduleVarianceViews {
    private AdaptiveScheduleVarianceViews() {}

    public static AdaptiveScheduleVarianceView toAdaptiveScheduleVarianceView(AdaptiveScheduleVariance item) {
        return new AdaptiveScheduleVarianceView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getPhone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveScheduleVarianceView> toAdaptiveScheduleVarianceViews(List<AdaptiveScheduleVariance> items) {
        List<AdaptiveScheduleVarianceView> views = new ArrayList<>();
        for (AdaptiveScheduleVariance item : items) {
            views.add(toAdaptiveScheduleVarianceView(item));
        }
        return views;
    }

    public static double sumAdaptiveScheduleVarianceView(AdaptiveScheduleVarianceView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRate + parsedWeight + parsedRatio;
    }
}
