package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendScheduleViews {
    private VendorSpendScheduleViews() {}

    public static VendorSpendScheduleView toVendorSpendScheduleView(VendorSpendSchedule item) {
        return new VendorSpendScheduleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getEndsAt()),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendScheduleView> toVendorSpendScheduleViews(List<VendorSpendSchedule> items) {
        List<VendorSpendScheduleView> views = new ArrayList<>();
        for (VendorSpendSchedule item : items) {
            views.add(toVendorSpendScheduleView(item));
        }
        return views;
    }

    public static double sumVendorSpendScheduleView(VendorSpendScheduleView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedRate + parsedCost + parsedCeiling;
    }
}
