package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledSweepPolicyViews {
    private ScheduledSweepPolicyViews() {}

    public static ScheduledSweepPolicyView toScheduledSweepPolicyView(ScheduledSweepPolicy item) {
        return new ScheduledSweepPolicyView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledSweepPolicyView> toScheduledSweepPolicyViews(List<ScheduledSweepPolicy> items) {
        List<ScheduledSweepPolicyView> views = new ArrayList<>();
        for (ScheduledSweepPolicy item : items) {
            views.add(toScheduledSweepPolicyView(item));
        }
        return views;
    }

    public static double sumScheduledSweepPolicyView(ScheduledSweepPolicyView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedLimit + parsedInterestRate;
    }
}
