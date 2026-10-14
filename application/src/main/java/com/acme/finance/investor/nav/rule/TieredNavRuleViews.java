package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNavRuleViews {
    private TieredNavRuleViews() {}

    public static TieredNavRuleView toTieredNavRuleView(TieredNavRule item) {
        return new TieredNavRuleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredNavRuleView> toTieredNavRuleViews(List<TieredNavRule> items) {
        List<TieredNavRuleView> views = new ArrayList<>();
        for (TieredNavRule item : items) {
            views.add(toTieredNavRuleView(item));
        }
        return views;
    }

    public static double sumTieredNavRuleView(TieredNavRuleView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedBookingDate + (double) parsedSequence + (double) parsedDurationMinutes;
    }
}
