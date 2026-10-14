package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRatingOverrideViews {
    private PrimaryRatingOverrideViews() {}

    public static PrimaryRatingOverrideView toPrimaryRatingOverrideView(PrimaryRatingOverride item) {
        return new PrimaryRatingOverrideView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Text.truncate(item.getGlAccount(), 120),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getDurationMinutes()),
                item.getSegment(),
                item.getNotes(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getRegion(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRatingOverrideView> toPrimaryRatingOverrideViews(List<PrimaryRatingOverride> items) {
        List<PrimaryRatingOverrideView> views = new ArrayList<>();
        for (PrimaryRatingOverride item : items) {
            views.add(toPrimaryRatingOverrideView(item));
        }
        return views;
    }

    public static double sumPrimaryRatingOverrideView(PrimaryRatingOverrideView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedRetries + (double) parsedDurationMinutes + (double) parsedTenorDays;
    }
}
