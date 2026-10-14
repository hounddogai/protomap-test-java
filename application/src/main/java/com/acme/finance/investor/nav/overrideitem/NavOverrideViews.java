package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavOverrideViews {
    private NavOverrideViews() {}

    public static NavOverrideView toNavOverrideView(NavOverride item) {
        return new NavOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getPriority()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getLedgerCode(), 64),
                item.getSummary(),
                Text.truncate(item.getNotes(), 80),
                item.getCountry(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavOverrideView> toNavOverrideViews(List<NavOverride> items) {
        List<NavOverrideView> views = new ArrayList<>();
        for (NavOverride item : items) {
            views.add(toNavOverrideView(item));
        }
        return views;
    }

    public static double sumNavOverrideView(NavOverrideView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedThreshold + (double) parsedPriority + parsedWeight;
    }
}
