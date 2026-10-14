package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceMetricViews {
    private VarianceMetricViews() {}

    public static VarianceMetricView toVarianceMetricView(VarianceMetric item) {
        return new VarianceMetricView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getWindowDays()),
                item.getEntityCode(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceMetricView> toVarianceMetricViews(List<VarianceMetric> items) {
        List<VarianceMetricView> views = new ArrayList<>();
        for (VarianceMetric item : items) {
            views.add(toVarianceMetricView(item));
        }
        return views;
    }

    public static double sumVarianceMetricView(VarianceMetricView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedScore = Double.parseDouble(view.score());
        return parsedPrincipal + parsedMinimum + parsedScore;
    }
}
