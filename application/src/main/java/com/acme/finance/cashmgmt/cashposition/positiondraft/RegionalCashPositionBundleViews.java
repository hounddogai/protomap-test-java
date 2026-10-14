package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCashPositionBundleViews {
    private RegionalCashPositionBundleViews() {}

    public static RegionalCashPositionBundleView toRegionalCashPositionBundleView(RegionalCashPositionBundle item) {
        return new RegionalCashPositionBundleView(
                item.getCode(),
                item.getName(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getAttempts()),
                item.getUnit(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCashPositionBundleView> toRegionalCashPositionBundleViews(List<RegionalCashPositionBundle> items) {
        List<RegionalCashPositionBundleView> views = new ArrayList<>();
        for (RegionalCashPositionBundle item : items) {
            views.add(toRegionalCashPositionBundleView(item));
        }
        return views;
    }

    public static double sumRegionalCashPositionBundleView(RegionalCashPositionBundleView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedScore = Double.parseDouble(view.score());
        return parsedPrincipal + (double) parsedAttempts + parsedScore;
    }
}
