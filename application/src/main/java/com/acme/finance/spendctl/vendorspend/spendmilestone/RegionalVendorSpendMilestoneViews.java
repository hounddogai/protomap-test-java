package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVendorSpendMilestoneViews {
    private RegionalVendorSpendMilestoneViews() {}

    public static RegionalVendorSpendMilestoneView toRegionalVendorSpendMilestoneView(RegionalVendorSpendMilestone item) {
        return new RegionalVendorSpendMilestoneView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVendorSpendMilestoneView> toRegionalVendorSpendMilestoneViews(List<RegionalVendorSpendMilestone> items) {
        List<RegionalVendorSpendMilestoneView> views = new ArrayList<>();
        for (RegionalVendorSpendMilestone item : items) {
            views.add(toRegionalVendorSpendMilestoneView(item));
        }
        return views;
    }

    public static double sumRegionalVendorSpendMilestoneView(RegionalVendorSpendMilestoneView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedCapacity + parsedMaximum;
    }
}
