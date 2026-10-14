package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRenewalRollupViews {
    private ScheduledRenewalRollupViews() {}

    public static ScheduledRenewalRollupView toScheduledRenewalRollupView(ScheduledRenewalRollup item) {
        return new ScheduledRenewalRollupView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                item.getExternalRef(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getVersion()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRenewalRollupView> toScheduledRenewalRollupViews(List<ScheduledRenewalRollup> items) {
        List<ScheduledRenewalRollupView> views = new ArrayList<>();
        for (ScheduledRenewalRollup item : items) {
            views.add(toScheduledRenewalRollupView(item));
        }
        return views;
    }

    public static double sumScheduledRenewalRollupView(ScheduledRenewalRollupView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedTenorDays + (double) parsedAttempts + parsedMinimum;
    }
}
