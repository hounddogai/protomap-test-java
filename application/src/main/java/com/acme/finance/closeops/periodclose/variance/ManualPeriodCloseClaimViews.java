package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPeriodCloseClaimViews {
    private ManualPeriodCloseClaimViews() {}

    public static ManualPeriodCloseClaimView toManualPeriodCloseClaimView(ManualPeriodCloseClaim item) {
        return new ManualPeriodCloseClaimView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getWindowDays()),
                item.getEntityCode(),
                Integer.toString(item.getLimit()),
                item.getCostCenter(),
                Integer.toString(item.getDurationMinutes()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPeriodCloseClaimView> toManualPeriodCloseClaimViews(List<ManualPeriodCloseClaim> items) {
        List<ManualPeriodCloseClaimView> views = new ArrayList<>();
        for (ManualPeriodCloseClaim item : items) {
            views.add(toManualPeriodCloseClaimView(item));
        }
        return views;
    }

    public static double sumManualPeriodCloseClaimView(ManualPeriodCloseClaimView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedCeiling + (double) parsedWindowDays + (double) parsedLimit;
    }
}
