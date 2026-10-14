package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredCovenantClaimViews {
    private TieredCovenantClaimViews() {}

    public static TieredCovenantClaimView toTieredCovenantClaimView(TieredCovenantClaim item) {
        return new TieredCovenantClaimView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getContactEmail(),
                item.getTimezone(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isArchived()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredCovenantClaimView> toTieredCovenantClaimViews(List<TieredCovenantClaim> items) {
        List<TieredCovenantClaimView> views = new ArrayList<>();
        for (TieredCovenantClaim item : items) {
            views.add(toTieredCovenantClaimView(item));
        }
        return views;
    }

    public static double sumTieredCovenantClaimView(TieredCovenantClaimView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedAmount + parsedThreshold + (double) parsedWindowDays;
    }
}
