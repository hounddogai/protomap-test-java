package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredLeaseRollupViews {
    private TieredLeaseRollupViews() {}

    public static TieredLeaseRollupView toTieredLeaseRollupView(TieredLeaseRollup item) {
        return new TieredLeaseRollupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getAttempts()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredLeaseRollupView> toTieredLeaseRollupViews(List<TieredLeaseRollup> items) {
        List<TieredLeaseRollupView> views = new ArrayList<>();
        for (TieredLeaseRollup item : items) {
            views.add(toTieredLeaseRollupView(item));
        }
        return views;
    }

    public static double sumTieredLeaseRollupView(TieredLeaseRollupView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedEndsAt + (double) parsedLimit + parsedFloorValue;
    }
}
