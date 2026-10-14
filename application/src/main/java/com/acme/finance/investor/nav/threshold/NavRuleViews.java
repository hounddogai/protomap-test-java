package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavRuleViews {
    private NavRuleViews() {}

    public static NavRuleView toNavRuleView(NavRule item) {
        return new NavRuleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavRuleView> toNavRuleViews(List<NavRule> items) {
        List<NavRuleView> views = new ArrayList<>();
        for (NavRule item : items) {
            views.add(toNavRuleView(item));
        }
        return views;
    }

    public static double sumNavRuleView(NavRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedExposure + (double) parsedCapacity + (double) parsedExpiresAt;
    }
}
