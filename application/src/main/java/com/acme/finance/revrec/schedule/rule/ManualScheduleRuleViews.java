package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualScheduleRuleViews {
    private ManualScheduleRuleViews() {}

    public static ManualScheduleRuleView toManualScheduleRuleView(ManualScheduleRule item) {
        return new ManualScheduleRuleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLabel(),
                item.getUnit(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualScheduleRuleView> toManualScheduleRuleViews(List<ManualScheduleRule> items) {
        List<ManualScheduleRuleView> views = new ArrayList<>();
        for (ManualScheduleRule item : items) {
            views.add(toManualScheduleRuleView(item));
        }
        return views;
    }

    public static double sumManualScheduleRuleView(ManualScheduleRuleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedTaxRate + (double) parsedCapacity + (double) parsedTenorDays;
    }
}
