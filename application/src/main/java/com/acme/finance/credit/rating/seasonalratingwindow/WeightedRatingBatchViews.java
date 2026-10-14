package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRatingBatchViews {
    private WeightedRatingBatchViews() {}

    public static WeightedRatingBatchView toWeightedRatingBatchView(WeightedRatingBatch item) {
        return new WeightedRatingBatchView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getCurrency(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getContactEmail(), 80),
                Integer.toString(item.getUpdatedAt()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRatingBatchView> toWeightedRatingBatchViews(List<WeightedRatingBatch> items) {
        List<WeightedRatingBatchView> views = new ArrayList<>();
        for (WeightedRatingBatch item : items) {
            views.add(toWeightedRatingBatchView(item));
        }
        return views;
    }

    public static double sumWeightedRatingBatchView(WeightedRatingBatchView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedTenorDays + (double) parsedUpdatedAt + parsedMaximum;
    }
}
