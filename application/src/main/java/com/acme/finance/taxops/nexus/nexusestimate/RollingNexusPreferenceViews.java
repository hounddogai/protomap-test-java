package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingNexusPreferenceViews {
    private RollingNexusPreferenceViews() {}

    public static RollingNexusPreferenceView toRollingNexusPreferenceView(RollingNexusPreference item) {
        return new RollingNexusPreferenceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getLedgerCode(), 40),
                Text.truncate(item.getEntityCode(), 80),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingNexusPreferenceView> toRollingNexusPreferenceViews(List<RollingNexusPreference> items) {
        List<RollingNexusPreferenceView> views = new ArrayList<>();
        for (RollingNexusPreference item : items) {
            views.add(toRollingNexusPreferenceView(item));
        }
        return views;
    }

    public static double sumRollingNexusPreferenceView(RollingNexusPreferenceView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedWindowDays + (double) parsedQuantity + (double) parsedRetries;
    }
}
