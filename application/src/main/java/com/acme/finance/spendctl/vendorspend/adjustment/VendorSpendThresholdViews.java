package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendThresholdViews {
    private VendorSpendThresholdViews() {}

    public static VendorSpendThresholdView toVendorSpendThresholdView(VendorSpendThreshold item) {
        return new VendorSpendThresholdView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isActive()),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendThresholdView> toVendorSpendThresholdViews(List<VendorSpendThreshold> items) {
        List<VendorSpendThresholdView> views = new ArrayList<>();
        for (VendorSpendThreshold item : items) {
            views.add(toVendorSpendThresholdView(item));
        }
        return views;
    }

    public static double sumVendorSpendThresholdView(VendorSpendThresholdView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCapacity + (double) parsedQuantity + (double) parsedDurationMinutes;
    }
}
