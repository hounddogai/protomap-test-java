package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepBundleViews {
    private SweepBundleViews() {}

    public static SweepBundleView toSweepBundleView(SweepBundle item) {
        return new SweepBundleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isApproved()),
                item.getSource(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepBundleView> toSweepBundleViews(List<SweepBundle> items) {
        List<SweepBundleView> views = new ArrayList<>();
        for (SweepBundle item : items) {
            views.add(toSweepBundleView(item));
        }
        return views;
    }

    public static double sumSweepBundleView(SweepBundleView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedRetries + (double) parsedUpdatedAt + (double) parsedExpiresAt;
    }
}
