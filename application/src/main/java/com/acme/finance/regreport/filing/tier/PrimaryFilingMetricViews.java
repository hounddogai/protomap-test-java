package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryFilingMetricViews {
    private PrimaryFilingMetricViews() {}

    public static PrimaryFilingMetricView toPrimaryFilingMetricView(PrimaryFilingMetric item) {
        return new PrimaryFilingMetricView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryFilingMetricView> toPrimaryFilingMetricViews(List<PrimaryFilingMetric> items) {
        List<PrimaryFilingMetricView> views = new ArrayList<>();
        for (PrimaryFilingMetric item : items) {
            views.add(toPrimaryFilingMetricView(item));
        }
        return views;
    }

    public static double sumPrimaryFilingMetricView(PrimaryFilingMetricView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedScore = Double.parseDouble(view.score());
        return parsedCeiling + (double) parsedGraceDays + parsedScore;
    }
}
