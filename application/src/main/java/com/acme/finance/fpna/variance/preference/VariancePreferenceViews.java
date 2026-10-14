package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VariancePreferenceViews {
    private VariancePreferenceViews() {}

    public static VariancePreferenceView toVariancePreferenceView(VariancePreference item) {
        return new VariancePreferenceView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCreatedAt()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VariancePreferenceView> toVariancePreferenceViews(List<VariancePreference> items) {
        List<VariancePreferenceView> views = new ArrayList<>();
        for (VariancePreference item : items) {
            views.add(toVariancePreferenceView(item));
        }
        return views;
    }

    public static double sumVariancePreferenceView(VariancePreferenceView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedCeiling + (double) parsedBatchSize + parsedAmount;
    }
}
