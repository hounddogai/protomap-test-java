package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualVendorSpendScheduleViews {
    private ManualVendorSpendScheduleViews() {}

    public static ManualVendorSpendScheduleView toManualVendorSpendScheduleView(ManualVendorSpendSchedule item) {
        return new ManualVendorSpendScheduleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isApproved()),
                item.getSegment(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualVendorSpendScheduleView> toManualVendorSpendScheduleViews(List<ManualVendorSpendSchedule> items) {
        List<ManualVendorSpendScheduleView> views = new ArrayList<>();
        for (ManualVendorSpendSchedule item : items) {
            views.add(toManualVendorSpendScheduleView(item));
        }
        return views;
    }

    public static double sumManualVendorSpendScheduleView(ManualVendorSpendScheduleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedInterestRate + parsedFloorValue;
    }
}
