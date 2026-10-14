package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingMappingViews {
    private RatingMappingViews() {}

    public static RatingMappingView toRatingMappingView(RatingMapping item) {
        return new RatingMappingView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getSummary(), 120),
                item.getSegment(),
                item.getCurrency(),
                item.getSource(),
                Text.truncate(item.getCategory(), 120),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getPriority()),
                item.getUnit(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingMappingView> toRatingMappingViews(List<RatingMapping> items) {
        List<RatingMappingView> views = new ArrayList<>();
        for (RatingMapping item : items) {
            views.add(toRatingMappingView(item));
        }
        return views;
    }

    public static double sumRatingMappingView(RatingMappingView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedPriority + (double) parsedExpiresAt;
    }
}
