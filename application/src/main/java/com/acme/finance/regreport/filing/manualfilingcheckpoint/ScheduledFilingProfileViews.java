package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledFilingProfileViews {
    private ScheduledFilingProfileViews() {}

    public static ScheduledFilingProfileView toScheduledFilingProfileView(ScheduledFilingProfile item) {
        return new ScheduledFilingProfileView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getUnit(), 120),
                Text.truncate(item.getLocale(), 80),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getUpdatedAt()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledFilingProfileView> toScheduledFilingProfileViews(List<ScheduledFilingProfile> items) {
        List<ScheduledFilingProfileView> views = new ArrayList<>();
        for (ScheduledFilingProfile item : items) {
            views.add(toScheduledFilingProfileView(item));
        }
        return views;
    }

    public static double sumScheduledFilingProfileView(ScheduledFilingProfileView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedScore + (double) parsedUpdatedAt;
    }
}
