package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalRollupViews {
    private RenewalRollupViews() {}

    public static RenewalRollupView toRenewalRollupView(RenewalRollup item) {
        return new RenewalRollupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getFiscalPeriod(),
                item.getLocale(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalRollupView> toRenewalRollupViews(List<RenewalRollup> items) {
        List<RenewalRollupView> views = new ArrayList<>();
        for (RenewalRollup item : items) {
            views.add(toRenewalRollupView(item));
        }
        return views;
    }

    public static double sumRenewalRollupView(RenewalRollupView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return (double) parsedLimit + (double) parsedCapacity + parsedDiscount;
    }
}
