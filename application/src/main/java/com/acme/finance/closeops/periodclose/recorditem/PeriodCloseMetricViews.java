package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseMetricViews {
    private PeriodCloseMetricViews() {}

    public static PeriodCloseMetricView toPeriodCloseMetricView(PeriodCloseMetric item) {
        return new PeriodCloseMetricView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getGlAccount(),
                item.getExternalRef(),
                Integer.toString(item.getLimit()),
                item.getCategory(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseMetricView> toPeriodCloseMetricViews(List<PeriodCloseMetric> items) {
        List<PeriodCloseMetricView> views = new ArrayList<>();
        for (PeriodCloseMetric item : items) {
            views.add(toPeriodCloseMetricView(item));
        }
        return views;
    }

    public static double sumPeriodCloseMetricView(PeriodCloseMetricView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedPrincipal + parsedRatio + (double) parsedLimit;
    }
}
