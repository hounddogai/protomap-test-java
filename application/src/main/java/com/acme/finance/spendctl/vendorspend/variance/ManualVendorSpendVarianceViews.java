package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualVendorSpendVarianceViews {
    private ManualVendorSpendVarianceViews() {}

    public static ManualVendorSpendVarianceView toManualVendorSpendVarianceView(ManualVendorSpendVariance item) {
        return new ManualVendorSpendVarianceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualVendorSpendVarianceView> toManualVendorSpendVarianceViews(List<ManualVendorSpendVariance> items) {
        List<ManualVendorSpendVarianceView> views = new ArrayList<>();
        for (ManualVendorSpendVariance item : items) {
            views.add(toManualVendorSpendVarianceView(item));
        }
        return views;
    }

    public static double sumManualVendorSpendVarianceView(ManualVendorSpendVarianceView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCreatedAt + parsedRatio + (double) parsedDurationMinutes;
    }
}
