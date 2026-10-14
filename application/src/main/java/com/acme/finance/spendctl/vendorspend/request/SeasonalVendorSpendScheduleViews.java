package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalVendorSpendScheduleViews {
    private SeasonalVendorSpendScheduleViews() {}

    public static SeasonalVendorSpendScheduleView toSeasonalVendorSpendScheduleView(SeasonalVendorSpendSchedule item) {
        return new SeasonalVendorSpendScheduleView(
                item.getCode(),
                item.getName(),
                item.getNotes(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalVendorSpendScheduleView> toSeasonalVendorSpendScheduleViews(List<SeasonalVendorSpendSchedule> items) {
        List<SeasonalVendorSpendScheduleView> views = new ArrayList<>();
        for (SeasonalVendorSpendSchedule item : items) {
            views.add(toSeasonalVendorSpendScheduleView(item));
        }
        return views;
    }

    public static double sumSeasonalVendorSpendScheduleView(SeasonalVendorSpendScheduleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return parsedFloorValue + parsedApprovalLimit;
    }
}
