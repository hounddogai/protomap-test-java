package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepPolicyViews {
    private SweepPolicyViews() {}

    public static SweepPolicyView toSweepPolicyView(SweepPolicy item) {
        return new SweepPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getEntityCode(),
                Integer.toString(item.getDurationMinutes()),
                item.getContactEmail(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepPolicyView> toSweepPolicyViews(List<SweepPolicy> items) {
        List<SweepPolicyView> views = new ArrayList<>();
        for (SweepPolicy item : items) {
            views.add(toSweepPolicyView(item));
        }
        return views;
    }

    public static double sumSweepPolicyView(SweepPolicyView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedDurationMinutes + (double) parsedExpiresAt + (double) parsedValueDate;
    }
}
