package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationPolicyViews {
    private AllocationPolicyViews() {}

    public static AllocationPolicyView toAllocationPolicyView(AllocationPolicy item) {
        return new AllocationPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationPolicyView> toAllocationPolicyViews(List<AllocationPolicy> items) {
        List<AllocationPolicyView> views = new ArrayList<>();
        for (AllocationPolicy item : items) {
            views.add(toAllocationPolicyView(item));
        }
        return views;
    }

    public static double sumAllocationPolicyView(AllocationPolicyView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedExposure + (double) parsedTenorDays + parsedCeiling;
    }
}
