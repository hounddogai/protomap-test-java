package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavPolicyViews {
    private NavPolicyViews() {}

    public static NavPolicyView toNavPolicyView(NavPolicy item) {
        return new NavPolicyView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavPolicyView> toNavPolicyViews(List<NavPolicy> items) {
        List<NavPolicyView> views = new ArrayList<>();
        for (NavPolicy item : items) {
            views.add(toNavPolicyView(item));
        }
        return views;
    }

    public static double sumNavPolicyView(NavPolicyView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedLimit + (double) parsedRetries + parsedMaximum;
    }
}
