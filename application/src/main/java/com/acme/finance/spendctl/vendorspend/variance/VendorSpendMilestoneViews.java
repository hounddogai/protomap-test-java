package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendMilestoneViews {
    private VendorSpendMilestoneViews() {}

    public static VendorSpendMilestoneView toVendorSpendMilestoneView(VendorSpendMilestone item) {
        return new VendorSpendMilestoneView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getVersion()),
                item.getDescription(),
                Text.truncate(item.getLabel(), 80),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendMilestoneView> toVendorSpendMilestoneViews(List<VendorSpendMilestone> items) {
        List<VendorSpendMilestoneView> views = new ArrayList<>();
        for (VendorSpendMilestone item : items) {
            views.add(toVendorSpendMilestoneView(item));
        }
        return views;
    }

    public static double sumVendorSpendMilestoneView(VendorSpendMilestoneView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedVersion;
    }
}
