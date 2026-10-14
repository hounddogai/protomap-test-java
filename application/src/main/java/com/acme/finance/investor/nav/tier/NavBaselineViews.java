package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavBaselineViews {
    private NavBaselineViews() {}

    public static NavBaselineView toNavBaselineView(NavBaseline item) {
        return new NavBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getGlAccount(),
                item.getEntityCode(),
                item.getSource(),
                item.getCurrency(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavBaselineView> toNavBaselineViews(List<NavBaseline> items) {
        List<NavBaselineView> views = new ArrayList<>();
        for (NavBaseline item : items) {
            views.add(toNavBaselineView(item));
        }
        return views;
    }

    public static double sumNavBaselineView(NavBaselineView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedExposure + (double) parsedGraceDays;
    }
}
