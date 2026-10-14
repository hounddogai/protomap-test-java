package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavScheduleViews {
    private NavScheduleViews() {}

    public static NavScheduleView toNavScheduleView(NavSchedule item) {
        return new NavScheduleView(
                item.getCode(),
                item.getTitle(),
                item.getReviewer(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavScheduleView> toNavScheduleViews(List<NavSchedule> items) {
        List<NavScheduleView> views = new ArrayList<>();
        for (NavSchedule item : items) {
            views.add(toNavScheduleView(item));
        }
        return views;
    }

    public static double sumNavScheduleView(NavScheduleView view) {
        double parsedCost = Double.parseDouble(view.cost());
        return parsedCost;
    }
}
