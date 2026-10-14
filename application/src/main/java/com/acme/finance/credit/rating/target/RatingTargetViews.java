package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingTargetViews {
    private RatingTargetViews() {}

    public static RatingTargetView toRatingTargetView(RatingTarget item) {
        return new RatingTargetView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getGlAccount(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingTargetView> toRatingTargetViews(List<RatingTarget> items) {
        List<RatingTargetView> views = new ArrayList<>();
        for (RatingTarget item : items) {
            views.add(toRatingTargetView(item));
        }
        return views;
    }

    public static double sumRatingTargetView(RatingTargetView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedMaximum + (double) parsedPriority;
    }
}
