package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredVendorSpendMilestoneViews {
    private TieredVendorSpendMilestoneViews() {}

    public static TieredVendorSpendMilestoneView toTieredVendorSpendMilestoneView(TieredVendorSpendMilestone item) {
        return new TieredVendorSpendMilestoneView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCurrency(), 40),
                Text.truncate(item.getSource(), 40),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredVendorSpendMilestoneView> toTieredVendorSpendMilestoneViews(List<TieredVendorSpendMilestone> items) {
        List<TieredVendorSpendMilestoneView> views = new ArrayList<>();
        for (TieredVendorSpendMilestone item : items) {
            views.add(toTieredVendorSpendMilestoneView(item));
        }
        return views;
    }

    public static double sumTieredVendorSpendMilestoneView(TieredVendorSpendMilestoneView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedWeight + parsedPrincipal + (double) parsedCreatedAt;
    }
}
