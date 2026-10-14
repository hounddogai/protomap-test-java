package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendEntryViews {
    private VendorSpendEntryViews() {}

    public static VendorSpendEntryView toVendorSpendEntryView(VendorSpendEntry item) {
        return new VendorSpendEntryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendEntryView> toVendorSpendEntryViews(List<VendorSpendEntry> items) {
        List<VendorSpendEntryView> views = new ArrayList<>();
        for (VendorSpendEntry item : items) {
            views.add(toVendorSpendEntryView(item));
        }
        return views;
    }

    public static double sumVendorSpendEntryView(VendorSpendEntryView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedWindowDays + parsedCost + (double) parsedRevision;
    }
}
