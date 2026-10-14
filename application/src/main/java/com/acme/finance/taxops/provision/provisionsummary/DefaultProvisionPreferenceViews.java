package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultProvisionPreferenceViews {
    private DefaultProvisionPreferenceViews() {}

    public static DefaultProvisionPreferenceView toDefaultProvisionPreferenceView(DefaultProvisionPreference item) {
        return new DefaultProvisionPreferenceView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultProvisionPreferenceView> toDefaultProvisionPreferenceViews(List<DefaultProvisionPreference> items) {
        List<DefaultProvisionPreferenceView> views = new ArrayList<>();
        for (DefaultProvisionPreference item : items) {
            views.add(toDefaultProvisionPreferenceView(item));
        }
        return views;
    }

    public static double sumDefaultProvisionPreferenceView(DefaultProvisionPreferenceView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedEndsAt + (double) parsedDurationMinutes + (double) parsedCreatedAt;
    }
}
