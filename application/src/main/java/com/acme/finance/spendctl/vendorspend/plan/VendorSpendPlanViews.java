package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendPlanViews {
    private VendorSpendPlanViews() {}

    public static VendorSpendPlanView toVendorSpendPlanView(VendorSpendPlan item) {
        return new VendorSpendPlanView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getGraceDays()),
                item.getUnit(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendPlanView> toVendorSpendPlanViews(List<VendorSpendPlan> items) {
        List<VendorSpendPlanView> views = new ArrayList<>();
        for (VendorSpendPlan item : items) {
            views.add(toVendorSpendPlanView(item));
        }
        return views;
    }

    public static double sumVendorSpendPlanView(VendorSpendPlanView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedVersion + parsedRatio + (double) parsedGraceDays;
    }
}
