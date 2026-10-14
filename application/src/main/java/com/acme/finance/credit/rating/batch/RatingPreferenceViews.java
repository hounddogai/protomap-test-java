package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingPreferenceViews {
    private RatingPreferenceViews() {}

    public static RatingPreferenceView toRatingPreferenceView(RatingPreference item) {
        return new RatingPreferenceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingPreferenceView> toRatingPreferenceViews(List<RatingPreference> items) {
        List<RatingPreferenceView> views = new ArrayList<>();
        for (RatingPreference item : items) {
            views.add(toRatingPreferenceView(item));
        }
        return views;
    }

    public static double sumRatingPreferenceView(RatingPreferenceView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedAttempts + (double) parsedSequence + parsedCeiling;
    }
}
