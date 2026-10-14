package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDriverRuleViews {
    private PendingDriverRuleViews() {}

    public static PendingDriverRuleView toPendingDriverRuleView(PendingDriverRule item) {
        return new PendingDriverRuleView(
                item.getCode(),
                item.getLabel(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getOwnerId(),
                Integer.toString(item.getEndsAt()),
                item.getCountry(),
                Integer.toString(item.getWindowDays()),
                item.getTimezone(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDriverRuleView> toPendingDriverRuleViews(List<PendingDriverRule> items) {
        List<PendingDriverRuleView> views = new ArrayList<>();
        for (PendingDriverRule item : items) {
            views.add(toPendingDriverRuleView(item));
        }
        return views;
    }

    public static double sumPendingDriverRuleView(PendingDriverRuleView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedScore + (double) parsedEndsAt + (double) parsedWindowDays;
    }
}
