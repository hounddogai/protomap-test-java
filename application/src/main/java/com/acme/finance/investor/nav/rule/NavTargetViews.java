package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavTargetViews {
    private NavTargetViews() {}

    public static NavTargetView toNavTargetView(NavTarget item) {
        return new NavTargetView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getLocale(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getTitle(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getInvoiceRef(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavTargetView> toNavTargetViews(List<NavTarget> items) {
        List<NavTargetView> views = new ArrayList<>();
        for (NavTarget item : items) {
            views.add(toNavTargetView(item));
        }
        return views;
    }

    public static double sumNavTargetView(NavTargetView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedCeiling + parsedCost + parsedInterestRate;
    }
}
