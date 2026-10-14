package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendOverrideViews {
    private VendorSpendOverrideViews() {}

    public static VendorSpendOverrideView toVendorSpendOverrideView(VendorSpendOverride item) {
        return new VendorSpendOverrideView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLocale(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getSource(),
                item.getTitle(),
                item.getCurrency(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendOverrideView> toVendorSpendOverrideViews(List<VendorSpendOverride> items) {
        List<VendorSpendOverrideView> views = new ArrayList<>();
        for (VendorSpendOverride item : items) {
            views.add(toVendorSpendOverrideView(item));
        }
        return views;
    }

    public static double sumVendorSpendOverrideView(VendorSpendOverrideView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedFloorValue + (double) parsedWindowDays + parsedWeight;
    }
}
