package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredRenewalGroupViews {
    private TieredRenewalGroupViews() {}

    public static TieredRenewalGroupView toTieredRenewalGroupView(TieredRenewalGroup item) {
        return new TieredRenewalGroupView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                item.getChecksum(),
                String.valueOf(item.isActive()),
                item.getCostCenter(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredRenewalGroupView> toTieredRenewalGroupViews(List<TieredRenewalGroup> items) {
        List<TieredRenewalGroupView> views = new ArrayList<>();
        for (TieredRenewalGroup item : items) {
            views.add(toTieredRenewalGroupView(item));
        }
        return views;
    }

    public static double sumTieredRenewalGroupView(TieredRenewalGroupView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedUpdatedAt + (double) parsedSequence;
    }
}
