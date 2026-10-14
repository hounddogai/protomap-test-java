package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingAdjustmentViews {
    private RatingAdjustmentViews() {}

    public static RatingAdjustmentView toRatingAdjustmentView(RatingAdjustment item) {
        return new RatingAdjustmentView(
                item.getCode(),
                item.getName(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCreatedAt()),
                item.getLedgerCode(),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingAdjustmentView> toRatingAdjustmentViews(List<RatingAdjustment> items) {
        List<RatingAdjustmentView> views = new ArrayList<>();
        for (RatingAdjustment item : items) {
            views.add(toRatingAdjustmentView(item));
        }
        return views;
    }

    public static double sumRatingAdjustmentView(RatingAdjustmentView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedScore = Double.parseDouble(view.score());
        return parsedRate + (double) parsedRetries + parsedScore;
    }
}
