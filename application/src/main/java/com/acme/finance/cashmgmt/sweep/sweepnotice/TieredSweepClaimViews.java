package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSweepClaimViews {
    private TieredSweepClaimViews() {}

    public static TieredSweepClaimView toTieredSweepClaimView(TieredSweepClaim item) {
        return new TieredSweepClaimView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                Text.truncate(item.getLocale(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getDescription(), 80),
                item.getContactEmail(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSweepClaimView> toTieredSweepClaimViews(List<TieredSweepClaim> items) {
        List<TieredSweepClaimView> views = new ArrayList<>();
        for (TieredSweepClaim item : items) {
            views.add(toTieredSweepClaimView(item));
        }
        return views;
    }

    public static double sumTieredSweepClaimView(TieredSweepClaimView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + (double) parsedQuantity + (double) parsedCapacity;
    }
}
