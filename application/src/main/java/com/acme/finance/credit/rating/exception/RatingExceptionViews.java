package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingExceptionViews {
    private RatingExceptionViews() {}

    public static RatingExceptionView toRatingExceptionView(RatingException item) {
        return new RatingExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingExceptionView> toRatingExceptionViews(List<RatingException> items) {
        List<RatingExceptionView> views = new ArrayList<>();
        for (RatingException item : items) {
            views.add(toRatingExceptionView(item));
        }
        return views;
    }

    public static double sumRatingExceptionView(RatingExceptionView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedGraceDays + (double) parsedLimit + (double) parsedStartsAt;
    }
}
