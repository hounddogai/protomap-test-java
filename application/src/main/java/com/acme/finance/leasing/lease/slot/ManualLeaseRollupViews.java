package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLeaseRollupViews {
    private ManualLeaseRollupViews() {}

    public static ManualLeaseRollupView toManualLeaseRollupView(ManualLeaseRollup item) {
        return new ManualLeaseRollupView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getCountry(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLeaseRollupView> toManualLeaseRollupViews(List<ManualLeaseRollup> items) {
        List<ManualLeaseRollupView> views = new ArrayList<>();
        for (ManualLeaseRollup item : items) {
            views.add(toManualLeaseRollupView(item));
        }
        return views;
    }

    public static double sumManualLeaseRollupView(ManualLeaseRollupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedGraceDays + parsedCost + parsedFxRate;
    }
}
