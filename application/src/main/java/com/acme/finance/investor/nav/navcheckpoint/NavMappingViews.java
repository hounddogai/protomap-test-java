package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavMappingViews {
    private NavMappingViews() {}

    public static NavMappingView toNavMappingView(NavMapping item) {
        return new NavMappingView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getPriority()),
                item.getChecksum(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getGraceDays()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavMappingView> toNavMappingViews(List<NavMapping> items) {
        List<NavMappingView> views = new ArrayList<>();
        for (NavMapping item : items) {
            views.add(toNavMappingView(item));
        }
        return views;
    }

    public static double sumNavMappingView(NavMappingView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedRevision + (double) parsedPriority + (double) parsedEndsAt;
    }
}
