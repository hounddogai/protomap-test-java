package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnScoreViews {
    private StatutoryReturnScoreViews() {}

    public static StatutoryReturnScoreView toStatutoryReturnScoreView(StatutoryReturnScore item) {
        return new StatutoryReturnScoreView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnScoreView> toStatutoryReturnScoreViews(List<StatutoryReturnScore> items) {
        List<StatutoryReturnScoreView> views = new ArrayList<>();
        for (StatutoryReturnScore item : items) {
            views.add(toStatutoryReturnScoreView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnScoreView(StatutoryReturnScoreView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedScore + (double) parsedBookingDate + (double) parsedUpdatedAt;
    }
}
