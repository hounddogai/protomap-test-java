package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryVendorSpendMilestoneViews {
    private PrimaryVendorSpendMilestoneViews() {}

    public static PrimaryVendorSpendMilestoneView toPrimaryVendorSpendMilestoneView(PrimaryVendorSpendMilestone item) {
        return new PrimaryVendorSpendMilestoneView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                item.getTitle(),
                Text.truncate(item.getTimezone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getTenorDays()),
                item.getCurrency(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryVendorSpendMilestoneView> toPrimaryVendorSpendMilestoneViews(List<PrimaryVendorSpendMilestone> items) {
        List<PrimaryVendorSpendMilestoneView> views = new ArrayList<>();
        for (PrimaryVendorSpendMilestone item : items) {
            views.add(toPrimaryVendorSpendMilestoneView(item));
        }
        return views;
    }

    public static double sumPrimaryVendorSpendMilestoneView(PrimaryVendorSpendMilestoneView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedCreatedAt + parsedRatio + (double) parsedTenorDays;
    }
}
