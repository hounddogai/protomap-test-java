package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionEntryViews {
    private DistributionEntryViews() {}

    public static DistributionEntryView toDistributionEntryView(DistributionEntry item) {
        return new DistributionEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getCostCenter(), 120),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getWindowDays()),
                item.getNotes(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isApproved()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionEntryView> toDistributionEntryViews(List<DistributionEntry> items) {
        List<DistributionEntryView> views = new ArrayList<>();
        for (DistributionEntry item : items) {
            views.add(toDistributionEntryView(item));
        }
        return views;
    }

    public static double sumDistributionEntryView(DistributionEntryView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedAttempts + (double) parsedWindowDays + (double) parsedRetries;
    }
}
