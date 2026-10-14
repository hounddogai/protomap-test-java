package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalNavGroupViews {
    private SeasonalNavGroupViews() {}

    public static SeasonalNavGroupView toSeasonalNavGroupView(SeasonalNavGroup item) {
        return new SeasonalNavGroupView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSource(),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalNavGroupView> toSeasonalNavGroupViews(List<SeasonalNavGroup> items) {
        List<SeasonalNavGroupView> views = new ArrayList<>();
        for (SeasonalNavGroup item : items) {
            views.add(toSeasonalNavGroupView(item));
        }
        return views;
    }

    public static double sumSeasonalNavGroupView(SeasonalNavGroupView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedRevision + (double) parsedDurationMinutes + (double) parsedLimit;
    }
}
