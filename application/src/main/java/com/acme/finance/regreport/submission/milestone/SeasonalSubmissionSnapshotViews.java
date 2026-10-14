package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalSubmissionSnapshotViews {
    private SeasonalSubmissionSnapshotViews() {}

    public static SeasonalSubmissionSnapshotView toSeasonalSubmissionSnapshotView(SeasonalSubmissionSnapshot item) {
        return new SeasonalSubmissionSnapshotView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getDurationMinutes()),
                item.getOwnerId(),
                Integer.toString(item.getStartsAt()),
                item.getReviewer(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalSubmissionSnapshotView> toSeasonalSubmissionSnapshotViews(List<SeasonalSubmissionSnapshot> items) {
        List<SeasonalSubmissionSnapshotView> views = new ArrayList<>();
        for (SeasonalSubmissionSnapshot item : items) {
            views.add(toSeasonalSubmissionSnapshotView(item));
        }
        return views;
    }

    public static double sumSeasonalSubmissionSnapshotView(SeasonalSubmissionSnapshotView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedDurationMinutes + (double) parsedStartsAt;
    }
}
