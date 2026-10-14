package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyFundMetricViews {
    private LegacyFundMetricViews() {}

    public static LegacyFundMetricView toLegacyFundMetricView(LegacyFundMetric item) {
        return new LegacyFundMetricView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getReviewer(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyFundMetricView> toLegacyFundMetricViews(List<LegacyFundMetric> items) {
        List<LegacyFundMetricView> views = new ArrayList<>();
        for (LegacyFundMetric item : items) {
            views.add(toLegacyFundMetricView(item));
        }
        return views;
    }

    public static double sumLegacyFundMetricView(LegacyFundMetricView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedMaximum + parsedFxRate + (double) parsedCapacity;
    }
}
