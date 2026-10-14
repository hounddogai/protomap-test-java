package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAttestationBaselineViews {
    private ScheduledAttestationBaselineViews() {}

    public static ScheduledAttestationBaselineView toScheduledAttestationBaselineView(ScheduledAttestationBaseline item) {
        return new ScheduledAttestationBaselineView(
                item.getCode(),
                item.getLabel(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAttestationBaselineView> toScheduledAttestationBaselineViews(List<ScheduledAttestationBaseline> items) {
        List<ScheduledAttestationBaselineView> views = new ArrayList<>();
        for (ScheduledAttestationBaseline item : items) {
            views.add(toScheduledAttestationBaselineView(item));
        }
        return views;
    }

    public static double sumScheduledAttestationBaselineView(ScheduledAttestationBaselineView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedExposure + (double) parsedGraceDays;
    }
}
