package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingScheduleViews {
    private RatingScheduleViews() {}

    public static RatingScheduleView toRatingScheduleView(RatingSchedule item) {
        return new RatingScheduleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getVersion()),
                item.getDescription(),
                Integer.toString(item.getGraceDays()),
                item.getCategory(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingScheduleView> toRatingScheduleViews(List<RatingSchedule> items) {
        List<RatingScheduleView> views = new ArrayList<>();
        for (RatingSchedule item : items) {
            views.add(toRatingScheduleView(item));
        }
        return views;
    }

    public static double sumRatingScheduleView(RatingScheduleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedVersion + (double) parsedGraceDays + (double) parsedRevision;
    }
}
