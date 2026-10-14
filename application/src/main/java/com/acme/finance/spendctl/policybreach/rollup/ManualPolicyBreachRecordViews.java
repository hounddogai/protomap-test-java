package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachRecordViews {
    private ManualPolicyBreachRecordViews() {}

    public static ManualPolicyBreachRecordView toManualPolicyBreachRecordView(ManualPolicyBreachRecord item) {
        return new ManualPolicyBreachRecordView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getLimit()),
                item.getGlAccount(),
                Integer.toString(item.getWindowDays()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPolicyBreachRecordView> toManualPolicyBreachRecordViews(List<ManualPolicyBreachRecord> items) {
        List<ManualPolicyBreachRecordView> views = new ArrayList<>();
        for (ManualPolicyBreachRecord item : items) {
            views.add(toManualPolicyBreachRecordView(item));
        }
        return views;
    }

    public static double sumManualPolicyBreachRecordView(ManualPolicyBreachRecordView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return parsedTaxRate + (double) parsedLimit + (double) parsedWindowDays;
    }
}
